// src/components/Share/ShareReport.tsx
import React, { useEffect, useState, useRef } from "react";
import {
  Dialog,
  DialogType,
  DialogFooter,
  PrimaryButton,
  DefaultButton,
  TextField,
  Label,
  Spinner,
  mergeStyles,
} from "@fluentui/react";
import { exportModalStyles, exportFormContainer } from "../Export/ExportModal.style";

type AADGroup = { id: string; displayName: string };

interface ShareReportProps {
  isOpen: boolean;
  onClose: () => void;
  reportId?: string;
  getAuthToken?: () => Promise<string> | string;
  onSuccess?: (result?: any) => void;
}

const chipStyle = mergeStyles({
  position: "relative",
  padding: "6px 12px",
  borderRadius: 16,
  background: "#f3f2f1",
  display: "inline-flex",
  alignItems: "center",
  marginRight: 8,
  marginBottom: 8,
});

const suggestionListStyle = mergeStyles({
  border: "1px solid #e1dfdd",
  borderRadius: 4,
  marginTop: 6,
  maxHeight: 160,
  overflow: "auto",
  background: "#fff",
  zIndex: 1000,
});

const SPLIT_RE = /[,\s;]+/;

function isValidEmail(s: string) {
  return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(s.trim());
}

export default function ShareReport({
  isOpen,
  onClose,
  reportId,
  getAuthToken,
  onSuccess,
}: ShareReportProps) {
  const [emailInput, setEmailInput] = useState("");
  const [emails, setEmails] = useState<string[]>([]);
  const [groupQuery, setGroupQuery] = useState("");
  const [groupSuggestions, setGroupSuggestions] = useState<AADGroup[]>([]);
  const [groups, setGroups] = useState<AADGroup[]>([]);
  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);

  const queryRef = useRef<number | null>(null);

  function resetState() {
    setEmailInput("");
    setEmails([]);
    setGroupQuery("");
    setGroups([]);
    setMessage("");
    setError(null);
    setGroupSuggestions([]);
    setLoading(false);
    setSuccess(null);
    if (queryRef.current) {
      window.clearTimeout(queryRef.current);
      queryRef.current = null;
    }
  }

  useEffect(() => {
    if (isOpen) {
      resetState();
    }
  }, [isOpen]);

  useEffect(() => {
    if (!groupQuery) {
      setGroupSuggestions([]);
      return;
    }
    if (queryRef.current) {
      window.clearTimeout(queryRef.current);
    }
    queryRef.current = window.setTimeout(async () => {
      try {
        const r = await fetch("/src/components/Share/demodata.json");
        const d = await r.json();
        const matches = (d.aadGroups || [])
          .filter(
            (g: any) =>
              g.id.toLowerCase().includes(groupQuery.toLowerCase()) ||
              (g.displayName &&
                g.displayName.toLowerCase().includes(groupQuery.toLowerCase()))
          )
          .slice(0, 20);
        setGroupSuggestions(matches);
      } catch (err) {
        console.warn("Group suggestion fetch failed", err);
      }
    }, 250);
    return () => {
      if (queryRef.current) window.clearTimeout(queryRef.current);
    };
  }, [groupQuery]);

  function addEmailCandidate(candidate?: string) {
    const value = (candidate ?? emailInput).trim();
    if (!value) return;
    const splitted = value.split(SPLIT_RE).map((s) => s.trim()).filter(Boolean);
    const newEmails = [...emails];
    let added = false;
    for (const s of splitted) {
      if (isValidEmail(s) && !newEmails.includes(s)) {
        newEmails.push(s);
        added = true;
      } else if (!isValidEmail(s)) {
        setError(`❌ Invalid email: ${s}`);
      }
    }
    if (added) {
      setEmails(newEmails);
      setError(null);
    }
    setEmailInput("");
  }

  function removeEmail(e: string) {
    setEmails((v) => v.filter((x) => x !== e));
  }

  function selectGroup(g: AADGroup) {
    if (!groups.find((x) => x.id === g.id)) {
      setGroups((v) => [...v, g]);
    }
    setGroupQuery("");
    setGroupSuggestions([]);
  }

  function removeGroup(id: string) {
    setGroups((v) => v.filter((g) => g.id !== id));
  }

  async function handleShare() {
    setError(null);
    setSuccess(null);

    if (emails.length === 0 || groups.length === 0) {
      setError("❌ Failed: Both email(s) and AAD group(s) are required.");
      return;
    }

    setLoading(true);
    try {
      const res = await fetch("/src/components/Share/demodata.json");
      const data = await res.json();

      const uniqueEmails = Array.from(new Set(emails.map((e) => e.trim().toLowerCase())));
      const uniqueGroups = Array.from(new Set(groups.map((g) => g.id.toLowerCase())));

      const errors: string[] = [];

      // Email validation
      uniqueEmails.forEach((email) => {
        if (!isValidEmail(email)) {
          errors.push(`❌ Invalid email format: ${email}`);
        } else if (!data.users.find((u: any) => u.email.toLowerCase() === email)) {
          errors.push(`❌ Failed: User does not exist - ${email}`);
        }
      });

      // Group validation
      uniqueGroups.forEach((gId) => {
        if (
          !data.aadGroups.find(
            (gg: any) =>
              gg.id.toLowerCase() === gId ||
              (gg.displayName && gg.displayName.toLowerCase() === gId)
          )
        ) {
          errors.push(`❌ Failed: AAD Group does not exist - ${gId}`);
        }
      });

      if (errors.length > 0) {
        setLoading(false);
        setError(errors.join("\n"));
        return;
      }

      // Success
      setLoading(false);
      setSuccess(`✔ Report shared successfully with ${uniqueEmails.length} user(s)`);

      if (onSuccess) {
        onSuccess({
          success: true,
          sharedWith: [
            ...uniqueEmails.map((e) => ({ type: "user", email: e })),
            ...uniqueGroups.map((id) => ({ type: "group", id })),
          ],
        });
      }
    } catch (err: any) {
      setLoading(false);
      setError(`❌ Failed: ${err?.message || "Unable to load demo data."}`);
    }
  }

  function handleClose() {
    resetState();
    onClose();
  }

  return (
    <Dialog
      hidden={!isOpen}
      onDismiss={handleClose}
      dialogContentProps={{
        type: DialogType.normal,
        title: (
          <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", width: "100%" }}>
            <div className="dialogHeading" style={{ width: "100%" }}>
              <span style={{ fontSize: 16, fontWeight: 600 }}>Share report</span>
            </div>
            <button
              onClick={handleClose}
              onMouseEnter={(e) => {
                e.currentTarget.style.color = "red";
                e.currentTarget.style.backgroundColor = "#f3f2f1e6";
              }}
              onMouseLeave={(e) => {
                e.currentTarget.style.color = "black";
                e.currentTarget.style.backgroundColor = "white";
              }}
              style={{
                backgroundColor: "white",
                fontSize: 20,
                cursor: "pointer",
                lineHeight: 1,
                height: 35,
                width: 30,
                color: "black",
                fontWeight: "light",
                padding: 0,
                textAlign: "center",
                border: "none",
              }}
              aria-label="Close"
            >
              ×
            </button>
          </div>
        ),
      }}
      modalProps={{
        isBlocking: false,
        styles: exportModalStyles,
      }}
    >
      <div style={exportFormContainer}>
        <div>
          <Label>Enter email addresses</Label>
          <div style={{ display: "flex", flexWrap: "wrap", gap: 8, marginTop: 8 }}>
            {emails.map((e) => (
              <div key={e} className={chipStyle}>
                <span>{e}</span>
                <button
                  onClick={() => removeEmail(e)}
                  onMouseEnter={(e) => {
                    e.currentTarget.style.backgroundColor = "#white";
                    e.currentTarget.style.color = "red";
                    }
                  }
                  onMouseLeave={(e) => {
                    e.currentTarget.style.backgroundColor = "#f3f2f1e6";
                    e.currentTarget.style.color = "black";
                    }
                  }
                  style={{
                    position: "absolute",
                    top: -6,
                    right: -6,
                    border: "none",
                    background: "#f3f2f1e6",
                    borderRadius: "50%",
                    width: 18,
                    height: 18,
                    cursor: "pointer",
                    fontSize: 12,
                    lineHeight: "16px",
                    textAlign: "center",
                    padding: 0,
                    color: "black",
                    boxShadow: "0 0 2px rgba(0,0,0,0.3)",
                  }}
                  aria-label={`Remove ${e}`}
                >
                  ×
                </button>
              </div>
            ))}
            <TextField
              value={emailInput}
              onChange={(_, val) => setEmailInput(val || "")}
              onKeyDown={(ev) => {
                if (["Enter", ",", "Tab"].includes(ev.key)) {
                  ev.preventDefault();
                  addEmailCandidate();
                } else if (ev.key === "Backspace" && !emailInput && emails.length) {
                  setEmails((v) => v.slice(0, -1));
                }
              }}
              placeholder="Type email and press Enter"
              styles={{ root: { minWidth: 220, flex: 1 } }}
            />
          </div>
        </div>

        <div>
          <Label>Select AAD groups</Label>
          <TextField
            value={groupQuery}
            onChange={(_, val) => setGroupQuery(val || "")}
            placeholder="Search groups..."
          />
          {groupSuggestions.length > 0 && (
            <div className={suggestionListStyle}>
              {groupSuggestions.map((g) => (
                <div key={g.id} style={{ padding: 8, cursor: "pointer" }} onClick={() => selectGroup(g)}>
                  {g.displayName} ({g.id})
                </div>
              ))}
            </div>
          )}
          <div style={{ display: "flex", flexWrap: "wrap", gap: 8, marginTop: 8 }}>
            {groups.map((g) => (
              <div key={g.id} className={chipStyle}>
                <span>{g.displayName}</span>
                <button
                  onClick={() => removeGroup(g.id)}
                  onMouseEnter={(e) => {
                    e.currentTarget.style.backgroundColor = "#white";
                    e.currentTarget.style.color = "red";
                    }
                  }
                  onMouseLeave={(e) => {
                    e.currentTarget.style.backgroundColor = "#f3f2f1e6";
                    e.currentTarget.style.color = "black";
                    }
                  }
                  style={{
                    position: "absolute",
                    top: -6,
                    right: -6,
                    border: "none",
                    background: "#f3f2f1e6",
                    borderRadius: "50%",
                    width: 18,
                    height: 18,
                    cursor: "pointer",
                    fontSize: 12,
                    lineHeight: "16px",
                    textAlign: "center",
                    padding: 0,
                    color: "black",
                    boxShadow: "0 0 2px rgba(0,0,0,0.3)",
                  }}
                  aria-label={`Remove group ${g.displayName}`}
                >
                  ×
                </button>
              </div>
            ))}
          </div>
        </div>

        <div>
          <Label>Message (optional)</Label>
          <TextField
            multiline
            rows={4}
            value={message}
            onChange={(_, v) => setMessage(v || "")}
            placeholder="Add a note (optional)"
          />
        </div>

        {error && (
          <div role="alert" aria-live="assertive" style={{ color: "#a4262c", whiteSpace: "pre-wrap", marginTop: 8 }}>
            {error}
          </div>
        )}

        {success && !error && (
          <div role="status" aria-live="polite" style={{ color: "#107c10", whiteSpace: "pre-wrap", marginTop: 8 }}>
            {success}
          </div>
        )}

        <DialogFooter>
          <DefaultButton onClick={handleClose} text="Cancel" />
          <PrimaryButton onClick={handleShare} text={loading ? "Sharing..." : "Share"} disabled={loading} />
          {loading && <Spinner size={16} label="Sharing..." />}
        </DialogFooter>
      </div>
    </Dialog>
  );
}
