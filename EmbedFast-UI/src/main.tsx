import { StrictMode, useEffect } from "react";
import { createRoot } from "react-dom/client";
import { Provider } from "react-redux";
import { store } from "./Store/store";
import App from "./App";
import { MsalProvider, AuthenticatedTemplate, UnauthenticatedTemplate } from "@azure/msal-react";
import { msalInstance, scopes } from "./authConfig";
import FullSpinner from "./components/FullSpinner";

function AuthGate() {
  useEffect(() => {
    msalInstance.handleRedirectPromise().then(response => {
      if (!response) {
        msalInstance.loginRedirect({ scopes });
      } else {
        sessionStorage.setItem("accessToken", response.accessToken);
      }
    }).catch(console.error);
  }, []);

  return <FullSpinner label="Redirecting to login..." />;
}

createRoot(document.getElementById("root")!).render(
  <StrictMode>
    <Provider store={store}>
      <MsalProvider instance={msalInstance}>
        <AuthenticatedTemplate>
          <App />
        </AuthenticatedTemplate>
        <UnauthenticatedTemplate>
          <AuthGate />
        </UnauthenticatedTemplate>
      </MsalProvider>
    </Provider>
  </StrictMode>
);
