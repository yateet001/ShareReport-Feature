// React imports
import { fireEvent, render, screen, waitFor } from '@testing-library/react';
import '@testing-library/jest-dom';

// Library imports
import { initializeIcons } from '@fluentui/react';

// Local imports
import Favorite from '../Favorite';
import { IFavoritePanelProp } from '../Favorite.types';
import { Asset, ReportResult, UserDetails } from '../../../App.types';

initializeIcons();

const mockSetIsFavoritePanelOpen = jest.fn();
const mockUpdateFavoriteReportAPI = jest.fn(() => Promise.resolve());
const mockSetIsFavoriteIconDisable = jest.fn();
const mockRefetch = jest.fn(() => Promise.resolve());

const mockReport: ReportResult = {
  assetId: 'r1',
  assetName: 'Report One',
  assetType: 'report',
  datasetId: 'ds1',
  embedUrl: 'https://embed.url',
  reportType: 'paginated',
  tenantAssetId: 'ta1',
  tenantId: 'tenant1',
  webUrl: 'https://web.url',
  roleName: 'Viewer',
  canCreate: false,
  canEdit: false,
  canExport: false,
  canView: true,
};

const mockAssets: Asset = {
  reports: [mockReport, { ...mockReport, assetId: 'r2', assetName: 'Report Two' }],
  dashboards: [],
  datasets: [],
};

const mockUserDetails: UserDetails = {
  userId: 'user1',
  tenants: [
    {
      tenantId: 'tenant1',
      tenantName: 'Tenant One',
      isOwner: true,
      defaultThemeId: 'theme1',
    },
  ],
  preferences: {
    defaultTenant: 'tenant1',
    theme: {},
    favorite: {
      tenant1: ['r1', 'r2'],
    },
  },
};

const mockSelectedReport: ReportResult = mockReport;

const defaultProps: IFavoritePanelProp = {
  isFavoritePanelOpen: true,
  setIsFavoritePanelOpen: mockSetIsFavoritePanelOpen,
  userDetails: mockUserDetails,
  updateFavoriteReportAPI: mockUpdateFavoriteReportAPI,
  isFavoriteReportLoading: false,
  isUserDetailsLoading: false,
  selectedReport: mockSelectedReport,
  setIsFavoriteIconDisable: mockSetIsFavoriteIconDisable,
  isFavoriteIconDisable: false,
  refetch: mockRefetch,
  assets: mockAssets,
};

describe('Favorite component', () => {
  beforeEach(() => {
    jest.clearAllMocks();
  });

  it('renders the panel and favorite reports', () => {
    render(<Favorite {...defaultProps} />);
    expect(screen.getByText('Favorites')).toBeInTheDocument();
    expect(screen.getByText('Report One')).toBeInTheDocument();
    expect(screen.getByText('Report Two')).toBeInTheDocument();
  });

  it('shows the favorite limit error message', () => {
    render(<Favorite {...defaultProps} />);
    expect(screen.getByText(/favorite report limit reached/i)).toBeInTheDocument();
  });

  it('closes the error message when cancel icon is clicked', () => {
    render(<Favorite {...defaultProps} />);
    // There are two elements with title "Close", get the error message close icon
    const closeIcons = screen.getAllByTitle('Close');
    // The error message close icon is the <i> element, not the button
    const errorCloseIcon = closeIcons.find(el => el.tagName.toLowerCase() === 'i');
    expect(errorCloseIcon).toBeDefined();
    if (errorCloseIcon) {
      fireEvent.click(errorCloseIcon);
    }
    expect(screen.queryByText(/favorite report limit reached/i)).not.toBeInTheDocument();
  });

  it('calls updateFavoriteReportAPI and closes panel on favorite icon click', async () => {
    render(<Favorite {...defaultProps} />);
    // Only select favorite icon buttons (not the panel close button)
    const favoriteButtons = screen
      .getAllByRole('button')
      .filter(btn => btn.querySelector('[data-icon-name="FavoriteStarFill"]'));
    fireEvent.click(favoriteButtons[0]);
    await waitFor(() => {
      expect(mockUpdateFavoriteReportAPI).toHaveBeenCalled();
      expect(mockSetIsFavoritePanelOpen).toHaveBeenCalled();
      expect(mockSetIsFavoriteIconDisable).toHaveBeenCalledWith(false);
      expect(mockRefetch).toHaveBeenCalled();
    });
  });

  it('disables favorite icon button when loading', () => {
    render(<Favorite {...defaultProps} isFavoriteReportLoading={true} />);
    const favoriteButtons = screen
      .getAllByRole('button')
      .filter(btn => btn.querySelector('[data-icon-name="FavoriteStarFill"]'));
    expect(favoriteButtons[0]).toBeDisabled();
  });

  it('disables favorite icon button when user details are loading', () => {
    render(<Favorite {...defaultProps} isUserDetailsLoading={true} />);
    const favoriteButtons = screen
      .getAllByRole('button')
      .filter(btn => btn.querySelector('[data-icon-name="FavoriteStarFill"]'));
    expect(favoriteButtons[0]).toBeDisabled();
  });

  it('does not render favorite reports if userDetails is missing', () => {
    render(<Favorite {...{ ...defaultProps, userDetails: undefined }} />);
    expect(screen.getByText('Favorites')).toBeInTheDocument();
    // Should not find report names
    expect(screen.queryByText('Report One')).not.toBeInTheDocument();
    expect(screen.queryByText('Report Two')).not.toBeInTheDocument();
  });

  it('does not render favorite reports if assets are missing', () => {
    render(<Favorite {...{ ...defaultProps, assets: undefined }} />);
    expect(screen.getByText('Favorites')).toBeInTheDocument();
    expect(screen.queryByText('Report One')).not.toBeInTheDocument();
    expect(screen.queryByText('Report Two')).not.toBeInTheDocument();
  });

  it('renders nothing if favorite list is empty', () => {
    const userDetails: UserDetails = {
      userId: 'user1',
      tenants: [
        {
          tenantId: 'tenant1',
          tenantName: 'Tenant One',
          isOwner: true,
          defaultThemeId: 'theme1',
        },
      ],
      preferences: {
        defaultTenant: 'tenant1',
        theme: {},
        favorite: {
          tenant1: [],
        },
      },
    };
    render(<Favorite {...defaultProps} userDetails={userDetails} />);
    expect(screen.getByText('Favorites')).toBeInTheDocument();
    // Should not find any report names
    expect(screen.queryByText('Report One')).not.toBeInTheDocument();
    expect(screen.queryByText('Report Two')).not.toBeInTheDocument();
  });
});
