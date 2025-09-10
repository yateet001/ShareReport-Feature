import { Report } from 'powerbi-client';
import { ReportResult } from '../../App.types';
import { Dispatch, SetStateAction } from 'react';
import { ITheme } from '../UserViewThemeModal/ThemeModal.types';
/**
 * Props for the Bookmarks component.
 *
 * @interface IBookmarkPanelProps
 * @extends {IEmbeddedReportProps}
 */
export interface IBookmarkPanelProps {
  selectedReport: ReportResult;
  embedToken: string;
  fetchNewEmbedToken: () => void;
  setEditMode: Dispatch<SetStateAction<boolean>>;
  editMode: boolean;
  isSavedPopup: boolean;
  setIsSavedPopup: Dispatch<SetStateAction<boolean>>;
  currentAppliedTheme: ITheme;
  setCurrentAppliedTheme: Dispatch<SetStateAction<ITheme>>;
  leftNavExpanded: boolean;
  isPanelOpen: boolean;
  openPanel: () => void;
  dismissPanel: () => void;
  reportState: Report;
  setReportState: (reportState: Report) => void;
  resetAllBookmarks: boolean;
  setResetAllBookmarks: (resetAllBookmarks: boolean) => void;
  getSearchedUsers?: (userName: string) => Promise<ISearchedUserDetail[]>;
  getUserName: (userId: string) => Promise<string>;
}

/**
 * Response format for bookmarks.
 *
 * @interface IBookmarkResponse
 */
export interface IBookmarkResponse {
  data: IBookmark[] | undefined;
  isError: boolean;
  isLoading: boolean;
}

/**
 * Details of a bookmark.
 *
 * @interface IBookmark
 */
export interface IBookmark {
  reportId: string;
  modifiedByUserId: string;
  reportBookmarkId: string;
  displayName: string;
  bookmarkState: string;
  isBookmarkApplied: boolean;
  type: string;
}

/**
 * Request format for creating or updating a bookmark.
 *
 * @interface IBookmarkRequest
 */
export interface IBookmarkRequest {
  bookmarkState: string;
  displayName: string;
  type: string;
}

/**
 * Response format for API calls.
 *
 * @interface ApiResponse
 */
export interface ApiResponse {
  message: string;
  statusCode: number;
}

/**
 * Request format for adding a bookmark.
 *
 * @interface AddBookmarkRequest
 */
export interface AddBookmarkRequest {
  reportId: string;
  body: IBookmarkRequest;
}

/**
 * Request format for deleting a bookmark.
 *
 * @interface DeleteBookmarkRequest
 */
export interface DeleteBookmarkRequest {
  reportId: string;
  bookmarkId: string;
}

/**
 * Extended request format for updating a bookmark.
 *
 * @interface UpdateBodyType
 */
export interface UpdateBodyType {
  displayName: string;
  type: string;
  bookmarkState: string;
}

/**
 * Request format for updating a bookmark.
 *
 * @interface UpdateBookmarkRequest
 */
//Type for body in update bookmark api
export interface UpdateBookmarkRequest {
  body: UpdateBodyType;
  reportBookmarkId: string;
  reportId: string;
}

/**
 * Request format for applying a bookmark.
 *
 * @interface ApplyBookmarkRequest
 */
export interface ApplyBookmarkRequest {
  reportId: string;
  bookmarkId: string;
}

/**
 * Props for the error component in bookmarks.
 *
 * @interface ErrorComponentProps
 */
export interface ErrorComponentProps {
  message: string;
  onDismiss: () => void;
}

/**
 * Enum for Bookmark Component Messages.
 *
 * @enum {string}
 */
export enum BookmarkMessages {
  UpdateFailed = 'Updating bookmark failed, please try again.',
  NameNotEmpty = 'Bookmark name cannot be empty',
  RenameFailed = 'Renaming bookmark failed, please try again.',
  AlreadyExists = 'Bookmark name already exists',
  SaveFailed = 'Saving bookmark failed, please try again.',
  LoadingFailed = 'Loading bookmarks failed, please try again.',
  DeleteFailed = 'Deleting bookmark failed, please try again.',
  ApplyFailed = 'Applying bookmark failed, please try again.',
  CaptureFailed = 'Capturing bookmark failed',
  NoBookmarksMessage = 'No bookmarks',
}

/**
 * Enum for bookmark action loading status.
 *
 * @type BookmarkLoadStatusType
 */
export type BookmarkLoadStatusType = { update: boolean; delete: boolean; create: boolean };

/**
 * Enum for Bookmark Types.
 *
 * @enum {string}
 */
export enum BookmarkTypes {
  Shared = 'shared',
  Personal = 'personal',
}

/**
 * Enum for Bookmark Component Labels and Titles.
 *
 * @enum {string}
 */
export enum BookmarkLablesAndTitles {
  BookmarkState = 'bookmarkState',
  MoreOptions = 'More options',
  Close = 'Close',
  Rename = 'Rename',
  Update = 'Update',
  Delete = 'Delete',
  ShareBookmark = 'Share Bookmark',
  RetrieveBookmark = 'Retrieve Bookmark',
  ManageBookmarks = 'Manage bookmarks',
  AddCurrentView = 'Add current view',
  ClearCurrentView = 'Clear current view',
  MyBookmarksKey = 'MyBookmarks',
  SharedBookmarksKey = 'SharedBookmarks',
}

export interface IUserDetail {
  userId: string;
  userName: string;
  email: string;
}

//Interface to store searched user Details
export interface ISearchedUserDetail {
  id: string;
  displayName: string;
  givenName: string;
  mail: string;
}

//Type for the body in the share report request
export interface IShareBookmarkRequest {
  reportId: string;
  reportBookmarkId: string;
  shareWithUsers: string[];
}

// Type for a single user in the Share report request
export interface ISharedUser {
  userId: string;
  email: string;
}

// Type for the response of the share bookmark request
export interface IShareBookmarkResponse {
  bookmark: IResponseBookmark[];
  successStatus: string;
}

// Type for the Bookmark in the response of the share bookmark request
export interface IResponseBookmark {
  reportBookmarkId: string;
  reportId: string;
  shareWithUser: string;
  modifiedByUserId: string;
  successStatus: string;
}

// Type for the body in the unshare report request
export interface IUnshareBookmarkRequest {
  reportId: string;
  reportBookmarkId: string;
  shareWithUsers: string[];
}

// Type for the body in the get bookmark shares request
export interface ISharedWithBookmarksRequest {
  reportId: string;
  reportBookmarkId: string;
}

// Type for the response of the 'get bookmark shares' request
export interface ISharedWithBookmarksResponse {
  shareWithUsers: string[];
}

// Type for the Custom Fetch Base Query Error
export declare type CustomFetchBaseQueryError = {
  status: number;
  data: {
    errorMessage: string;
    statusCode: number;
  };
};

/**
 * Enum for Share Bookmark Messages
 */
export enum ShareBookmarkMessages {
  SuccessMessage = 'Bookmark shared successfully',
  PartialSuccessMessage = 'Partial Successful',
}

/**
 * Enum for Unshare Bookmark Messages
 */
export enum UnshareBookmarkMessages {
  FailedRevokeMessage = 'Failed to revoke access',
}
