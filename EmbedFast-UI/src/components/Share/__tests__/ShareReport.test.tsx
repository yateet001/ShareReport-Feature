// React imports
import { act, fireEvent, render, screen } from '@testing-library/react';
import '@testing-library/jest-dom';

// External library imports
import { BrowserRouter } from 'react-router-dom';
import { Provider } from 'react-redux';
import configureMockStore from 'redux-mock-store';
import thunk from 'redux-thunk';
import { initializeIcons } from '@fluentui/react';
import { FetchBaseQueryError } from '@reduxjs/toolkit/query';

// Local imports
import ShareReport from '../ShareReport';
import { ISearchedUserDetail } from '../ShareReport.types';
import * as userApi from '../../../Store/userAPISlice';
import appInsights from '../../../helpers/TelemetryHelper';

// Mock the dependencies - only mock the specific API methods used in the component
jest.mock('../../../Store/userAPISlice', () => ({
  useGetUserDetailsQuery: jest.fn(),
  useGetUsersWithAccessQuery: jest.fn(),
  useRevokeAccessOnReportMutation: jest.fn(),
  useShareReportMutation: jest.fn(),
}));

// Mock the SharePanel component from package-file
jest.mock('package-file', () => ({
  SharePanel: jest.fn(props => (
    <div data-testid="mock-share-panel">
      <button
        data-testid="share-button"
        onClick={async () => {
          try {
            await props.shareReportFunction();
          } catch (err) {
            // Error expected in some tests
          }
        }}>
        Share
      </button>
      <button
        data-testid="revoke-button"
        onClick={async () => {
          try {
            await props.revokeAccessFunction([{ userId: 'user-1', email: 'user1@example.com' }]);
          } catch (err) {
            // Error expected in some tests
          }
        }}>
        Revoke Access
      </button>
    </div>
  )),
}));

// Mock AppInsights
jest.mock('../../../helpers/TelemetryHelper', () => ({
  trackTrace: jest.fn(),
}));

// Mock data for users with access
const mockUsersWithAccess = [{ userId: 'user-1' }, { userId: 'user-2' }];

// Mock user details
const mockUserDetails = {
  userId: 'current-user',
  tenants: [{ tenantId: 'tenant-123', tenantName: 'Test Tenant', isOwner: true }],
  preferences: {
    defaultTenant: 'tenant-123',
    theme: { dark: 'd1', light: 'l1' },
    favorite: { reports: ['r1', 'r2'] },
  },
};

// Default mock implementations
const defaultMockShareTrigger = jest.fn().mockImplementation(() => ({
  unwrap: jest.fn().mockResolvedValue({ statusCode: 201 }),
}));

const defaultMockRevokeTrigger = jest.fn().mockImplementation(() => ({
  unwrap: jest.fn().mockResolvedValue({ statusCode: 201 }),
}));

const defaultRefetchMock = jest.fn();

// Create mock store
const mockStore = configureMockStore([thunk]);
const store = mockStore({});

beforeAll(() => {
  initializeIcons();
});

beforeEach(() => {
  jest.clearAllMocks();

  // Mock hook returns
  (userApi.useGetUserDetailsQuery as jest.Mock).mockReturnValue({
    data: mockUserDetails,
    isLoading: false,
    isError: false,
  });

  (userApi.useGetUsersWithAccessQuery as jest.Mock).mockReturnValue({
    data: mockUsersWithAccess,
    isLoading: false,
    isError: false,
    refetch: defaultRefetchMock,
  });

  // Mock share mutation
  (userApi.useShareReportMutation as jest.Mock).mockReturnValue([
    defaultMockShareTrigger,
    { isLoading: false },
  ]);

  // Mock revoke mutation
  (userApi.useRevokeAccessOnReportMutation as jest.Mock).mockReturnValue([
    defaultMockRevokeTrigger,
    { isLoading: false },
  ]);
});

describe('ShareReport Component Tests', () => {
  // Test props
  const mockProps = {
    isSharePanelOpen: true,
    dismissSharePanel: jest.fn(),
    getSearchedUsers: jest.fn(() =>
      Promise.resolve([
        { id: 'user-1', displayName: 'User 1', givenName: 'User', mail: 'user1@example.com' },
        { id: 'user-2', displayName: 'User 2', givenName: 'User', mail: 'user2@example.com' },
      ] as ISearchedUserDetail[]),
    ),
    reportId: 'report-123',
    getUserName: jest.fn((userId: string) => Promise.resolve(`User ${userId}`)),
    getEmailAddress: jest.fn((userId: string) => Promise.resolve(`${userId}@example.com`)),
  };

  // Helper function to render component with Redux store
  const renderWithStore = (ui: React.ReactElement) => {
    return render(
      <BrowserRouter>
        <Provider store={store}>{ui}</Provider>
      </BrowserRouter>,
    );
  };
  test('renders SharePanel with correct props', async () => {
    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    expect(screen.getByTestId('mock-share-panel')).toBeInTheDocument();
  });

  test('calls shareReportFunction when share button is clicked', async () => {
    // Setup a mock trigger function to track calls
    const mockShareTrigger = jest.fn().mockImplementation(() => ({
      unwrap: jest.fn().mockResolvedValue({ statusCode: 201 }),
    }));
    (userApi.useShareReportMutation as jest.Mock).mockReturnValue([
      mockShareTrigger,
      { isLoading: false },
    ]);

    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    const shareButton = screen.getByTestId('share-button');

    await act(async () => {
      fireEvent.click(shareButton);
    });

    // Verify the share mutation was called
    expect(mockShareTrigger).toHaveBeenCalled();
  });
  test('calls revokeAccessFunction when revoke button is clicked', async () => {
    // Setup a mock trigger function to track calls
    const mockRevokeTrigger = jest.fn().mockImplementation(() => ({
      unwrap: jest.fn().mockResolvedValue({ statusCode: 201 }),
    }));
    (userApi.useRevokeAccessOnReportMutation as jest.Mock).mockReturnValue([
      mockRevokeTrigger,
      { isLoading: false },
    ]);

    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    const revokeButton = screen.getByTestId('revoke-button');

    await act(async () => {
      fireEvent.click(revokeButton);
    });

    // Verify the revoke mutation was called
    expect(mockRevokeTrigger).toHaveBeenCalled();
  });

  test('fetches usernames for users with access when component is mounted', async () => {
    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    // Verify getUserName was called for each user in the access list
    expect(mockProps.getUserName).toHaveBeenCalledTimes(mockUsersWithAccess.length);
    expect(mockProps.getEmailAddress).toHaveBeenCalledTimes(mockUsersWithAccess.length);
  });
  test('handles error when sharing report fails', async () => {
    const mockError: FetchBaseQueryError = {
      status: 500,
      data: 'Error sharing report',
    };

    // Create unwrap mock that can be tracked separately
    const unwrapMock = jest.fn().mockRejectedValue(mockError);

    // Setup mock with error response
    const mockShareMutationTrigger = jest.fn().mockImplementation(() => ({
      unwrap: unwrapMock,
    }));

    (userApi.useShareReportMutation as jest.Mock).mockReturnValue([
      mockShareMutationTrigger,
      { isLoading: false },
    ]);

    // Spy on console.error to prevent test output noise
    jest.spyOn(console, 'error').mockImplementation();

    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    const shareButton = screen.getByTestId('share-button');

    // Use try-catch to handle the expected promise rejection
    try {
      await act(async () => {
        fireEvent.click(shareButton);
      });
    } catch (error) {
      // Expected error - it's OK if we get here
    }

    // Verify the share mutation trigger was called
    expect(mockShareMutationTrigger).toHaveBeenCalled();
    // Verify unwrap was called
    expect(unwrapMock).toHaveBeenCalled();
  });
  test('handles error when revoking access fails', async () => {
    const mockError = {
      status: 500,
      data: 'Error revoking access',
    } as FetchBaseQueryError;

    // Create unwrap mock that can be tracked separately
    const unwrapMock = jest.fn().mockRejectedValue(mockError);

    // Setup mock with error response
    const mockRevokeMutationTrigger = jest.fn().mockImplementation(() => ({
      unwrap: unwrapMock,
    }));

    (userApi.useRevokeAccessOnReportMutation as jest.Mock).mockReturnValue([
      mockRevokeMutationTrigger,
      { isLoading: false },
    ]);

    // Spy on console.error to prevent test output noise
    jest.spyOn(console, 'error').mockImplementation();

    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    const revokeButton = screen.getByTestId('revoke-button');

    // Use try-catch to handle the expected promise rejection
    try {
      await act(async () => {
        fireEvent.click(revokeButton);
      });
    } catch (error) {
      // Expected error - it's OK if we get here
    }

    // Verify the revoke mutation was called
    expect(mockRevokeMutationTrigger).toHaveBeenCalled();
    expect(unwrapMock).toHaveBeenCalled();
  });
  test('refetches the users with access list after successful share', async () => {
    const refetchMock = jest.fn();

    (userApi.useGetUsersWithAccessQuery as jest.Mock).mockReturnValue({
      data: mockUsersWithAccess,
      isLoading: false,
      refetch: refetchMock,
    });

    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    const shareButton = screen.getByTestId('share-button');

    await act(async () => {
      fireEvent.click(shareButton);
    });

    expect(refetchMock).toHaveBeenCalled();
  });

  test('refetches the users with access list after successful revoke', async () => {
    const refetchMock = jest.fn();

    (userApi.useGetUsersWithAccessQuery as jest.Mock).mockReturnValue({
      data: mockUsersWithAccess,
      isLoading: false,
      refetch: refetchMock,
    });

    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    const revokeButton = screen.getByTestId('revoke-button');

    await act(async () => {
      fireEvent.click(revokeButton);
    });

    expect(refetchMock).toHaveBeenCalled();
  });
  test('displays loading state when fetching users with access', async () => {
    (userApi.useGetUsersWithAccessQuery as jest.Mock).mockReturnValue({
      data: null,
      isLoading: true,
      refetch: jest.fn(),
    });

    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    expect(screen.getByTestId('mock-share-panel')).toBeInTheDocument();
  });

  test('handles empty users with access list', async () => {
    (userApi.useGetUsersWithAccessQuery as jest.Mock).mockReturnValue({
      data: [],
      isLoading: false,
      refetch: jest.fn(),
    });

    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    expect(screen.getByTestId('mock-share-panel')).toBeInTheDocument();
  });

  test('handles error in user details query', async () => {
    (userApi.useGetUserDetailsQuery as jest.Mock).mockReturnValue({
      data: null,
      isLoading: false,
      isError: true,
      error: { status: 500, data: 'Error fetching user details' },
    });

    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    expect(screen.getByTestId('mock-share-panel')).toBeInTheDocument();
  });

  test('handles loading state during share mutation', async () => {
    (userApi.useShareReportMutation as jest.Mock).mockReturnValue([
      defaultMockShareTrigger,
      { isLoading: true },
    ]);

    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    expect(screen.getByTestId('mock-share-panel')).toBeInTheDocument();
  });

  test('handles loading state during revoke mutation', async () => {
    (userApi.useRevokeAccessOnReportMutation as jest.Mock).mockReturnValue([
      defaultMockRevokeTrigger,
      { isLoading: true },
    ]);

    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    expect(screen.getByTestId('mock-share-panel')).toBeInTheDocument();
  });

  test('handles error in getSearchedUsers', async () => {
    const mockPropsWithSearchError = {
      ...mockProps,
      getSearchedUsers: jest.fn().mockRejectedValue(new Error('Failed to search users')),
    };

    // Spy on console.error to prevent test output noise
    jest.spyOn(console, 'error').mockImplementation();

    await act(async () => {
      renderWithStore(<ShareReport {...mockPropsWithSearchError} />);
    });

    expect(screen.getByTestId('mock-share-panel')).toBeInTheDocument();
  });

  test('handles invalid user data in access list', async () => {
    const invalidUserData = [
      { userId: 'invalid-1' },
      { userId: 'invalid-2' },
      { userId: 'valid-user' },
    ];

    (userApi.useGetUsersWithAccessQuery as jest.Mock).mockReturnValue({
      data: invalidUserData,
      isLoading: false,
      refetch: jest.fn(),
    });

    // Mock getUserName to return null for invalid users
    const mockGetUserName = jest.fn().mockImplementation((userId: string) => {
      if (userId === 'invalid-1' || userId === 'invalid-2') {
        return Promise.resolve(null);
      }
      return Promise.resolve(`User ${userId}`);
    });

    const mockPropsWithInvalidUsers = {
      ...mockProps,
      getUserName: mockGetUserName,
    };

    await act(async () => {
      renderWithStore(<ShareReport {...mockPropsWithInvalidUsers} />);
    });

    expect(screen.getByTestId('mock-share-panel')).toBeInTheDocument();
  });

  test('handles empty search results', async () => {
    const mockPropsWithEmptySearch = {
      ...mockProps,
      getSearchedUsers: jest.fn().mockResolvedValue([]),
    };

    await act(async () => {
      renderWithStore(<ShareReport {...mockPropsWithEmptySearch} />);
    });

    expect(screen.getByTestId('mock-share-panel')).toBeInTheDocument();
  });

  test('handles share report with different response status codes', async () => {
    const mockShareTrigger = jest.fn().mockImplementation(() => ({
      unwrap: jest.fn().mockResolvedValue({ statusCode: 400 }),
    }));

    (userApi.useShareReportMutation as jest.Mock).mockReturnValue([
      mockShareTrigger,
      { isLoading: false },
    ]);

    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    const shareButton = screen.getByTestId('share-button');
    await act(async () => {
      fireEvent.click(shareButton);
    });

    // Verify refetch is not called for non-201 status
    expect(defaultRefetchMock).not.toHaveBeenCalled();
  });

  test('handles trackTrace when userDetails is undefined', async () => {
    (userApi.useGetUserDetailsQuery as jest.Mock).mockReturnValue({
      data: undefined,
      isLoading: false,
      isError: false,
    });

    const mockError: FetchBaseQueryError = {
      status: 500,
      data: 'Error sharing report',
    };

    const unwrapMock = jest.fn().mockRejectedValue(mockError);
    const mockShareTrigger = jest.fn().mockImplementation(() => ({
      unwrap: unwrapMock,
    }));

    (userApi.useShareReportMutation as jest.Mock).mockReturnValue([
      mockShareTrigger,
      { isLoading: false },
    ]);

    await act(async () => {
      renderWithStore(<ShareReport {...mockProps} />);
    });

    const shareButton = screen.getByTestId('share-button');

    try {
      await act(async () => {
        fireEvent.click(shareButton);
      });
    } catch (error) {
      // Expected error
    }

    expect(appInsights.trackTrace).toHaveBeenCalledWith(
      { message: 'Sharing report operation failed' },
      { userId: 'user not found' },
    );
  });

  test('handles case when getEmailAddress returns null', async () => {
    const testUserWithoutEmail = {
      ...mockProps,
      getEmailAddress: jest.fn().mockResolvedValue(null),
    };

    await act(async () => {
      renderWithStore(<ShareReport {...testUserWithoutEmail} />);
    });

    expect(screen.getByTestId('mock-share-panel')).toBeInTheDocument();
  });
});
