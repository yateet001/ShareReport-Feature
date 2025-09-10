import { useEffect, useState } from 'react';
import { FetchBaseQueryError } from '@reduxjs/toolkit/query';
import {
  useGetUserDetailsQuery,
  useGetUsersWithAccessQuery,
  useRevokeAccessOnReportMutation,
  useShareReportMutation,
} from '../../Store/userAPISlice';
import {
  IRevokeReportAccessRequest,
  IRevokeReportAccessResponse,
  ISharePanelProps,
  IShareReportRequest,
  IShareReportResponse,
  IUser,
  IUserDetail,
} from './ShareReport.types';
import { SharePanel } from 'package-file';
import appInsights from '../../helpers/TelemetryHelper';

/**
 * Share Report
 * @param props Props for Share Report
 * @returns Share Report
 */
export default function ShareReport(props: ISharePanelProps) {
  const [shareReport] = useShareReportMutation();
  const [revokeAccess] = useRevokeAccessOnReportMutation();
  const {
    data: manageAccessUsersList,
    isLoading: manageAccessUsersLoading,
    refetch: refetchManageAccessUsersList,
  } = useGetUsersWithAccessQuery({
    reportId: props.reportId,
  });
  const [notifyByEmailShare, setNotifyByEmailShare] = useState<boolean>(true);
  const [notifyByEmailRevoke, setNotifyByEmailRevoke] = useState<boolean>(true);
  const [manageAccessUsernames, setManageAccessUsernames] = useState<IUserDetail[]>([]);
  const [isManageUsernamesLoading, setIsManageUsernamesLoading] = useState<boolean>(true);
  const { data: userDetails } = useGetUserDetailsQuery();
  const [shareUserList, setShareUserList] = useState<IUserDetail[]>([]);

  /**
   * Shares the report with the selected users.
   *
   * @returns {Promise<void>} A promise that resolves if the report is shared successfully,
   *                          or rejects with an error object if the sharing fails.
   */
  const shareReportFunction = async (): Promise<void> => {
    const shareList: IUser[] = shareUserList.map(user => ({
      userId: user.userId,
      email: user.email,
    }));
    try {
      const request: IShareReportRequest = {
        reportId: props.reportId,
        shareList: shareList,
        notifyByEmail: notifyByEmailShare,
      };
      const response: IShareReportResponse = await shareReport(request).unwrap();
      // send email (message)
      if (response.statusCode === 201) {
        // 201 - shared successfully
        refetchManageAccessUsersList();
      }
      return Promise.resolve();
    } catch (err) {
      appInsights.trackTrace(
        {
          message: 'Sharing report operation failed',
        },
        {
          userId: userDetails?.userId || 'user not found',
        },
      );
      const error = err as FetchBaseQueryError;
      return Promise.reject(error.data);
    }
  };

  /**
   * Revokes the access on the report for the selected users
   *
   * @param revokedUser takes an array of strings which contain the users whose access is to be revoked
   * @returns {Promise<void>} A promise that resolves if the report is shared successfully,
   *                          or rejects with an error object if the sharing fails.
   */
  const revokeReportAcessFunc = async (revokedUser: IUser[]): Promise<void> => {
    try {
      const request: IRevokeReportAccessRequest = {
        reportId: props.reportId,
        sharedWith: revokedUser,
        notifyByEmail: notifyByEmailRevoke,
      };
      const response: IRevokeReportAccessResponse = await revokeAccess(request).unwrap();
      if (response.statusCode === 201) {
        refetchManageAccessUsersList();
      }
      return Promise.resolve();
    } catch (err) {
      appInsights.trackTrace(
        {
          message: 'Revoking report access failed',
        },
        {
          userId: userDetails?.userId || 'user not found',
        },
      );
      console.error('Failed to revoke Acess', err);
      return Promise.reject(err);
    }
  };

  /**
   *  Fetches the usernames for the users in the manageAccessUsersList
   */
  useEffect(() => {
    const fetchUsernames = async () => {
      setIsManageUsernamesLoading(true);
      if (manageAccessUsersList && !manageAccessUsersLoading) {
        const userdetails: IUserDetail[] = await Promise.all(
          manageAccessUsersList.map(async user => {
            const userName = await props.getUserName(user.userId);
            const email = await props.getEmailAddress(user.userId);
            return { userId: user.userId, userName, email };
          }),
        );
        setManageAccessUsernames(userdetails);
      }
    };

    fetchUsernames().then(() => setIsManageUsernamesLoading(false));
  }, [manageAccessUsersList, manageAccessUsersLoading]);

  return (
    <SharePanel
      isSharePanelOpen={props.isSharePanelOpen}
      dismissSharePanel={props.dismissSharePanel}
      getSearchedUsers={props.getSearchedUsers}
      shareReportFunction={shareReportFunction}
      setNotifyByEmailShare={setNotifyByEmailShare}
      notifyByEmailRevoke={notifyByEmailRevoke}
      setNotifyByEmailRevoke={setNotifyByEmailRevoke}
      notifyByEmailFlag={notifyByEmailShare}
      manageAccessUsernames={manageAccessUsernames}
      revokeAccessFunction={revokeReportAcessFunc}
      currentUser={userDetails}
      isManageUsernamesLoading={isManageUsernamesLoading}
      shareUserList={shareUserList}
      setShareUserList={setShareUserList}
    />
  );
}
