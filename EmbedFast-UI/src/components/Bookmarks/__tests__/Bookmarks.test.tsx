/* eslint-disable max-lines */
// React imports
import '@testing-library/jest-dom';
import { act, fireEvent, render, screen, waitFor, within } from '@testing-library/react';

// External library imports
import { Provider } from 'react-redux';
import configureMockStore from 'redux-mock-store';
import thunk from 'redux-thunk';
import { initializeIcons } from '@fluentui/react';

// Local imports
import Bookmark from '../Bookmarks';
import { ShareBookmarkMessages } from '../Bookmarks.types';
import { dummyReportResult, mockReportState, theme } from '../../../helpers/TestHelpers';
import {
  useCreateBookmarkMutation,
  useDeleteBookmarkMutation,
  useGetBookmarksQuery,
  useGetSharedWithUsersQuery,
  useGetUserDetailsQuery,
  useShareBookmarkMutation,
  useUnshareBookmarkMutation,
  useUpdateBookmarkMutation,
} from '../../../Store/userAPISlice';

jest.mock('../../../Store/userAPISlice', () => ({
  useGetUserDetailsQuery: jest.fn(),
  useGetBookmarksQuery: jest.fn(),
  useGetSharedWithUsersQuery: jest.fn(),
  useShareBookmarkMutation: jest.fn(),
  useCreateBookmarkMutation: jest.fn(),
  useDeleteBookmarkMutation: jest.fn(),
  useUpdateBookmarkMutation: jest.fn(),
  useUnshareBookmarkMutation: jest.fn(),
}));
const mockStore = configureMockStore([thunk]);

describe('Test for Bookmarks panel', () => {
  const initialState = { data: { isBookmarkApplied: false } };
  const store = mockStore(initialState);

  beforeAll(() => {
    initializeIcons();
  });
  (useGetUserDetailsQuery as jest.Mock).mockReturnValue({
    data: {
      userId: 'test-user-id',
      tenants: [
        {
          tenantId: 'tenant-123',
          tenantName: 'Test Tenant',
          isOwner: true,
          defaultThemeId: 'theme-xyz',
        },
      ],
      preferences: {
        defaultTenant: 'tenant-123',
        theme: { dark: 'd1', light: 'l1' },
        favorite: { reports: ['r1', 'r2'] },
      },
    },
    isLoading: false,
    isError: false,
  });

  (useGetBookmarksQuery as jest.Mock).mockReturnValue({
    data: [
      {
        reportId: 'report-123',
        modifiedByUserId: 'test-user-id',
        reportBookmarkId: 'bookmark-001',
        displayName: 'First Bookmark',
        bookmarkState: '{}',
        isBookmarkApplied: false,
        type: 'Manual',
      },
    ],
    isFetching: false,
    isError: false,
  });

  (useGetSharedWithUsersQuery as jest.Mock).mockReturnValue({
    data: ['user-101', 'user-102'],
    isLoading: false,
    error: undefined,
  });

  const mockGetSearchedUsers = jest.fn((_userName: string) =>
    Promise.resolve([
      {
        id: 'user-001',
        displayName: 'John Doe',
        givenName: 'John',
        mail: 'john@example.com',
      },
    ]),
  );
  const mockMutationTriggerWithUnwrap = jest.fn(() => ({
    unwrap: () => Promise.resolve({ successStatus: '' }),
  }));
  (useShareBookmarkMutation as jest.Mock).mockReturnValue([mockMutationTriggerWithUnwrap]);

  (useUnshareBookmarkMutation as jest.Mock).mockReturnValue([
    mockMutationTriggerWithUnwrap,
    { isLoading: false },
  ]);

  const mockDeleteTrigger = jest.fn(() => Promise.resolve());
  (useDeleteBookmarkMutation as jest.Mock).mockReturnValue([
    mockDeleteTrigger,
    { isLoading: false },
  ]);

  const mockUpdateBookmarkTrigger = jest.fn(() => Promise.resolve());
  (useUpdateBookmarkMutation as jest.Mock).mockReturnValue([
    mockUpdateBookmarkTrigger,
    { isLoading: false },
  ]);
  const useCreateBookmarkTrigger = jest.fn(() => Promise.resolve());
  (useCreateBookmarkMutation as jest.Mock).mockReturnValue([
    useCreateBookmarkTrigger,
    { isLoading: false },
  ]);

  test('Click on save current view', async () => {
    await act(async () =>
      render(
        <Provider store={store}>
          <Bookmark
            isPanelOpen={true}
            openPanel={jest.fn()}
            leftNavExpanded={false}
            dismissPanel={jest.fn()}
            reportState={mockReportState}
            setReportState={jest.fn()}
            resetAllBookmarks={false}
            setResetAllBookmarks={jest.fn()}
            selectedReport={dummyReportResult}
            embedToken="test-token"
            fetchNewEmbedToken={jest.fn()}
            editMode={true}
            setEditMode={jest.fn()}
            isSavedPopup={true}
            setIsSavedPopup={jest.fn()}
            currentAppliedTheme={theme}
            setCurrentAppliedTheme={jest.fn()}
            getUserName={jest.fn()}
          />
        </Provider>,
      ),
    );

    const saveCurrentViewBtn = screen.getByText('Add current view');
    expect(saveCurrentViewBtn).toBeInTheDocument();
    await act(async () => {
      fireEvent.click(saveCurrentViewBtn);
    });
    const bookmarksField = screen.getByPlaceholderText('Bookmark Name');
    await act(async () => {
      fireEvent.change(bookmarksField, {
        target: { value: 'test' },
      });
    });
    const saveBtn = screen.getByText('Save');
    await act(async () => {
      fireEvent.click(saveBtn);
    });
  });
  test('Click on update bookmark', async () => {
    await act(async () =>
      render(
        <Provider store={store}>
          <Bookmark
            isPanelOpen={true}
            openPanel={jest.fn()}
            leftNavExpanded={false}
            dismissPanel={jest.fn()}
            reportState={mockReportState}
            setReportState={jest.fn()}
            resetAllBookmarks={false}
            setResetAllBookmarks={jest.fn()}
            selectedReport={dummyReportResult}
            embedToken="test-token"
            fetchNewEmbedToken={jest.fn()}
            editMode={true}
            setEditMode={jest.fn()}
            isSavedPopup={true}
            setIsSavedPopup={jest.fn()}
            currentAppliedTheme={theme}
            setCurrentAppliedTheme={jest.fn()}
            getUserName={jest.fn()}
          />
        </Provider>,
      ),
    );

    const moreOptions_btn = screen.getAllByTitle('More options');
    expect(moreOptions_btn[0]).toBeInTheDocument();
    act(() => {
      fireEvent.click(moreOptions_btn[0]);
    });

    const update_btn = screen.getByText('Update');
    expect(update_btn).toBeInTheDocument();
    await act(async () => {
      fireEvent.click(update_btn);
    });
  });
  test('Click on delete bookmark', async () => {
    await act(async () =>
      render(
        <Provider store={store}>
          <Bookmark
            isPanelOpen={true}
            openPanel={jest.fn()}
            leftNavExpanded={false}
            dismissPanel={jest.fn()}
            reportState={mockReportState}
            setReportState={jest.fn()}
            resetAllBookmarks={false}
            setResetAllBookmarks={jest.fn()}
            selectedReport={dummyReportResult}
            embedToken="test-token"
            fetchNewEmbedToken={jest.fn()}
            editMode={true}
            setEditMode={jest.fn()}
            isSavedPopup={true}
            setIsSavedPopup={jest.fn()}
            currentAppliedTheme={theme}
            setCurrentAppliedTheme={jest.fn()}
            getUserName={jest.fn()}
          />
        </Provider>,
      ),
    );

    const moreOptions_btn = screen.getAllByTitle('More options');
    expect(moreOptions_btn[0]).toBeInTheDocument();
    act(() => {
      fireEvent.click(moreOptions_btn[0]);
    });

    const delete_btn = screen.getByText('Delete');
    expect(delete_btn).toBeInTheDocument();
    await act(async () => {
      fireEvent.click(delete_btn);
    });
  });
  test('Click on share bookmark', async () => {
    await act(async () =>
      render(
        <Provider store={store}>
          <Bookmark
            isPanelOpen={true}
            openPanel={jest.fn()}
            leftNavExpanded={false}
            dismissPanel={jest.fn()}
            reportState={mockReportState}
            setReportState={jest.fn()}
            resetAllBookmarks={false}
            setResetAllBookmarks={jest.fn()}
            selectedReport={dummyReportResult}
            embedToken="test-token"
            fetchNewEmbedToken={jest.fn()}
            editMode={true}
            setEditMode={jest.fn()}
            isSavedPopup={true}
            setIsSavedPopup={jest.fn()}
            currentAppliedTheme={theme}
            setCurrentAppliedTheme={jest.fn()}
            getUserName={jest.fn()}
          />
        </Provider>,
      ),
    );

    const moreOptions_btn = screen.getAllByTitle('More options');
    expect(moreOptions_btn[0]).toBeInTheDocument();
    act(() => {
      fireEvent.click(moreOptions_btn[0]);
    });

    const share_btn = screen.getByText('Make bookmark public');
    expect(share_btn).toBeInTheDocument();
    await act(async () => {
      fireEvent.click(share_btn);
    });
  });
  test('Click on Share bookmark individually ', async () => {
    const mockGetUserName = jest.fn((_userId: string) => Promise.resolve('John Doe'));

    await act(async () =>
      render(
        <Provider store={store}>
          <Bookmark
            isPanelOpen={true}
            openPanel={jest.fn()}
            leftNavExpanded={false}
            dismissPanel={jest.fn()}
            reportState={mockReportState}
            setReportState={jest.fn()}
            resetAllBookmarks={false}
            setResetAllBookmarks={jest.fn()}
            selectedReport={dummyReportResult}
            embedToken="test-token"
            fetchNewEmbedToken={jest.fn()}
            editMode={true}
            setEditMode={jest.fn()}
            isSavedPopup={true}
            setIsSavedPopup={jest.fn()}
            currentAppliedTheme={theme}
            setCurrentAppliedTheme={jest.fn()}
            getUserName={mockGetUserName}
            getSearchedUsers={mockGetSearchedUsers}
          />
        </Provider>,
      ),
    );
    const moreOption_btn = screen.findByTitle('More options');
    await act(async () => {
      fireEvent.click(await moreOption_btn);
    });
    await act(async () => {
      fireEvent.click(await screen.findByText('Share bookmark individually'));
    });

    const dialog = await screen.findByRole('dialog');

    const search = within(dialog).getByPlaceholderText('Search User');
    await act(async () => {
      fireEvent.focus(search);
    });
    await act(async () => {
      fireEvent.change(search, { target: { value: 'John Doe' } });
    });

    await waitFor(() => {
      expect(mockGetSearchedUsers).toHaveBeenCalledWith('John Doe');
    });

    const option = await screen.findByText('John Doe');
    await act(async () => {
      fireEvent.click(option);
    });

    const shareBtn = within(dialog).getByRole('button', { name: /share/i });
    await act(async () => {
      fireEvent.click(shareBtn);
    });
    await waitFor(() =>
      expect(screen.getByText('Bookmark shared successfully')).toBeInTheDocument(),
    );
  }, 8000);
  test('Click on Share bookmark individually ', async () => {
    const mockGetUserName = jest.fn((_userId: string) => Promise.resolve('John Doe'));
    const partialResp = {
      successStatus: ShareBookmarkMessages.PartialSuccessMessage,
      bookmark: [{ shareWithUser: 'u42', successStatus: '406; permission denied' }],
    };
    const mockMutationTriggerWithUnwrap = jest.fn(() => ({
      unwrap: () => Promise.resolve(partialResp),
    }));
    (useShareBookmarkMutation as jest.Mock).mockReturnValue([
      mockMutationTriggerWithUnwrap,
      { isLoading: false },
    ]);

    await act(async () =>
      render(
        <Provider store={store}>
          <Bookmark
            isPanelOpen={true}
            openPanel={jest.fn()}
            leftNavExpanded={false}
            dismissPanel={jest.fn()}
            reportState={mockReportState}
            setReportState={jest.fn()}
            resetAllBookmarks={false}
            setResetAllBookmarks={jest.fn()}
            selectedReport={dummyReportResult}
            embedToken="test-token"
            fetchNewEmbedToken={jest.fn()}
            editMode={true}
            setEditMode={jest.fn()}
            isSavedPopup={true}
            setIsSavedPopup={jest.fn()}
            currentAppliedTheme={theme}
            setCurrentAppliedTheme={jest.fn()}
            getUserName={mockGetUserName}
            getSearchedUsers={mockGetSearchedUsers}
          />
        </Provider>,
      ),
    );
    await act(async () => {
      fireEvent.click(await screen.findByTitle('More options'));
    });
    await act(async () => {
      fireEvent.click(await screen.findByText('Share bookmark individually'));
    });
    const dialog = await screen.findByRole('dialog');

    const search = within(dialog).getByPlaceholderText('Search User');
    await act(async () => {
      fireEvent.focus(search);
    });
    await act(async () => {
      fireEvent.change(search, { target: { value: 'John Doe' } });
    });

    await waitFor(() => {
      expect(mockGetSearchedUsers).toHaveBeenCalledWith('John Doe');
    });

    const option = await screen.findByText('John Doe');
    await act(async () => {
      fireEvent.click(option);
    });

    const shareBtn = within(dialog).getByRole('button', { name: /share/i });
    await act(async () => {
      fireEvent.click(shareBtn);
    });
  });
});
