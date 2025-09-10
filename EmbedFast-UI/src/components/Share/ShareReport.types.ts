export interface ISharePanelProps {
  isSharePanelOpen: boolean;
  dismissSharePanel: () => void;
  getSearchedUsers?: (userName: string) => Promise<ISearchedUserDetail[]>;
  reportId: string;
  getUserName: (userId: string) => Promise<string>;
  getEmailAddress: (userId: string) => Promise<string>;
}

//Interface to store searched user Details
export interface ISearchedUserDetail {
  id: string;
  displayName: string;
  givenName: string;
  mail: string;
}

//Type for the body in the share report request
export interface IShareReportRequest {
  shareList?: IUser[];
  notifyByEmail: boolean;
  reportId: string;
}

// Type for a single user in the Share report request and revoke report access request
export interface IUser {
  userId: string;
  email: string;
}

// Type for the body in the share report response
export interface IShareReportResponse {
  message?: string;
  statusCode: number;
  errorMessage?: string;
}

// Type for request to get the users with whom the report is shared with
export interface ISharedWithReportRequest {
  reportId: string;
}

// Type for the reponse for the call which gets the users with whom the report is shared with
export interface ISharedWithUsers {
  userId: string;
}

// Type for the body in the revoke access request
export interface IRevokeReportAccessRequest {
  reportId: string;
  notifyByEmail: boolean;
  sharedWith?: IUser[];
}

// Type for the response in revoke report access
export interface IRevokeReportAccessResponse {
  message: string;
  statusCode: number;
}

// Interface for the user Details
export interface IUserDetail {
  userId: string;
  userName: string;
  email: string;
}
