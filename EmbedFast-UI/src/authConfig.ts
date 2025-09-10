import { PublicClientApplication } from "@azure/msal-browser";

export const scopes = ["user.read"];

export const msalInstance = new PublicClientApplication({
  auth: {
    clientId: "f27db361-2d7b-4b77-99d0-0cf47aa047ae",
    authority: `https://login.microsoftonline.com/e4d98dd2-9199-42e5-ba8b-da3e763ede2e`,
    redirectUri: "http://localhost:3000", // match Azure
  },
  cache: {
    storeAuthStateInCookie: true,
  },
});
