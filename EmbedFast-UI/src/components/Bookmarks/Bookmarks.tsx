/* eslint-disable no-prototype-builtins */
/* eslint-disable max-lines */
import { useState } from 'react';
import { UserDetails } from '../../App.types';
import {
  BookmarkLoadStatusType,
  CustomFetchBaseQueryError,
  IBookmarkPanelProps,
  IBookmarkResponse,
  IShareBookmarkRequest,
  IShareBookmarkResponse,
  IUnshareBookmarkRequest,
  IUserDetail,
  ShareBookmarkMessages,
} from './Bookmarks.types';
import { useAppDispatch, useAppSelector } from '../../Store/StoreHook';
import {
  useCreateBookmarkMutation,
  useDeleteBookmarkMutation,
  useGetBookmarksQuery,
  useGetSharedWithUsersQuery,
  useGetUserDetailsQuery,
  useShareBookmarkMutation,
  useUnshareBookmarkMutation,
  useUpdateBookmarkMutation,
} from '../../Store/userAPISlice';
import { setIsBookmarkApplied } from '../../Store/Reducers';
import { BookmarkComponent } from 'package-file';
import appInsights from '../../helpers/TelemetryHelper';

/**
 * Functional component for managing and displaying bookmarks.
 *
 * @export
 * @param {IBookmarkPanelProps} props - The properties for the Bookmarks component.
 * @returns {JSX.Element} The rendered Bookmarks component.
 */
export default function Bookmarks(props: IBookmarkPanelProps) {
  const dispatch = useAppDispatch(); // Dispatcher for API Calls

  const { data: userDetails } = useGetUserDetailsQuery();
  const {
    data,
    isError,
    isFetching: isLoading,
  } = useGetBookmarksQuery(props.selectedReport.assetId, {
    skip:
      props.selectedReport.reportType !== 'PowerBIReport' ||
      props.selectedReport.assetType !== 'Report',
  });
  const [createBookmark, { isLoading: isCreatingBookmark }] = useCreateBookmarkMutation();
  const [deleteBookmark, { isLoading: isDeletingBookmark }] = useDeleteBookmarkMutation();
  const [updateBookmark, { isLoading: isUpdatingBookmark }] = useUpdateBookmarkMutation();
  const [bookmarkId, setBookmarkId] = useState<string>('');

  const bookmarkActionLoadingStatus: BookmarkLoadStatusType = {
    update: isUpdatingBookmark,
    create: isCreatingBookmark,
    delete: isDeletingBookmark,
  };

  const bookmark: IBookmarkResponse = {
    data,
    isError,
    isLoading,
  };

  const isBookmarkApplied = useAppSelector(state => state.data.isBookmarkApplied);

  const setBookmarkApplied = (value: boolean) => {
    dispatch(setIsBookmarkApplied(value));
  };
  const [shareUserList, setShareUserList] = useState<IUserDetail[]>([]);

  // share bookmarks
  const [shareBookmark] = useShareBookmarkMutation();
  const shareBookmarkFunction = async (): Promise<string> => {
    const shareList: string[] = shareUserList.map(user => user.userId);
    try {
      const request: IShareBookmarkRequest = {
        reportId: props.selectedReport.assetId,
        shareWithUsers: shareList,
        reportBookmarkId: bookmarkId,
      };
      let response: IShareBookmarkResponse = { bookmark: [], successStatus: '' };
      await shareBookmark(request)
        .unwrap()
        .then(res => {
          response = res;
        });

      if (response.successStatus === ShareBookmarkMessages.PartialSuccessMessage) {
        const failedUsernames: string[] = [];
        for (const bookmark of response.bookmark) {
          const statusCode = bookmark.successStatus.split(';')[0];
          if (statusCode === '406') {
            // getting the name of the user.
            const userName = await props.getUserName(bookmark.shareWithUser);
            failedUsernames.push(userName);
          }
        }
        if (failedUsernames.length > 0) {
          const usernamesString = failedUsernames.join(', ');
          throw new Error(
            `The following users could not be shared the bookmark: ${usernamesString}.`,
          );
        }
      }
      return Promise.resolve(ShareBookmarkMessages.SuccessMessage);
    } catch (err) {
      appInsights.trackTrace(
        {
          message: 'Sharing bookmark failed',
        },
        {
          userId: userDetails?.userId || 'user not found',
        },
      );
      const error = err as Error;
      return Promise.reject(error.message);
    }
  };

  // get users with whom the bookmark is shared
  const {
    data: sharedWithUsers,
    error: sharedWithFetchError,
    isLoading: shareWithFetchLoading,
  } = useGetSharedWithUsersQuery(
    bookmarkId
      ? {
          reportId: props.selectedReport.assetId,
          reportBookmarkId: bookmarkId,
        }
      : {
          reportId: '',
          reportBookmarkId: '',
        },
    {
      skip: bookmarkId ? false : true,
    },
  );

  // unshare bookmarks
  const [unshareBookmark, { isLoading: isUnshareBookmarkLoading }] = useUnshareBookmarkMutation();
  const [unshareUserList, setUnshareUserList] = useState<string[]>([]);
  const unshareBookmarkFunction = async () => {
    try {
      const request: IUnshareBookmarkRequest = {
        reportId: props.selectedReport.assetId,
        reportBookmarkId: bookmarkId,
        shareWithUsers: unshareUserList,
      };
      await unshareBookmark(request).unwrap();
      setUnshareUserList([]);
      return Promise.resolve();
    } catch (err) {
      appInsights.trackTrace({
        message: 'Failed to revoke access',
      });
      return Promise.reject(err);
    }
  };

  return (
    <>
      <BookmarkComponent
        bookmark={bookmark}
        createBookmark={createBookmark}
        updateBookmark={updateBookmark}
        deleteBookmark={deleteBookmark}
        bookmarkActionLoadStatus={bookmarkActionLoadingStatus}
        isPanelOpen={props.isPanelOpen}
        openPanel={props.openPanel}
        dismissPanel={props.dismissPanel}
        reportState={props.reportState}
        setReportState={props.setReportState}
        bookmarkApplied={isBookmarkApplied}
        setBookmarkApplied={setBookmarkApplied}
        resetAllBookmarks={props.resetAllBookmarks}
        setResetAllBookmarks={props.setResetAllBookmarks}
        selectedReport={props.selectedReport}
        embedToken={props.embedToken}
        fetchNewEmbedToken={props.fetchNewEmbedToken}
        userDetails={userDetails as UserDetails}
        shareUserList={shareUserList}
        setShareUserList={setShareUserList}
        getSearchedUsers={props.getSearchedUsers}
        shareBookmarkFunction={shareBookmarkFunction}
        setBookmarkId={setBookmarkId}
        sharedWithUsers={sharedWithUsers}
        getUserName={props.getUserName}
        unShareUserList={unshareUserList}
        setUnshareUserList={setUnshareUserList}
        unshareBookmarkFunction={unshareBookmarkFunction}
        isUnshareBookmarkLoading={isUnshareBookmarkLoading}
        sharedWithFetchError={sharedWithFetchError as CustomFetchBaseQueryError}
        shareWithFetchLoading={shareWithFetchLoading}
      />
    </>
  );
}
