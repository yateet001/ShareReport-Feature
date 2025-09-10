import { Asset, ReportResult, UserDetails } from '../../App.types';
import { IFavoriteReport } from '../../Store/APIcalls.types';

/**
 * Interface for the props used in the Favorite component.
 *
 * @interface IFavoritePanelProp
 */
export interface IFavoritePanelProp {
  isFavoritePanelOpen: boolean;
  setIsFavoritePanelOpen: (isOpen: boolean) => void;
  userDetails: UserDetails | undefined;
  /**
   * API call to update the favorite report.
   *
   * @param obj - The favorite report details.
   * @returns A promise that resolves when the update is complete.
   */
  // eslint-disable-next-line @typescript-eslint/no-explicit-any
  updateFavoriteReportAPI: (obj: IFavoriteReport) => Promise<any>;
  isFavoriteReportLoading: boolean;
  isUserDetailsLoading: boolean;
  selectedReport: ReportResult;
  setIsFavoriteIconDisable: (isFavoriteIconDisable: boolean) => void;
  isFavoriteIconDisable: boolean;
  /**
   * Function to refetch data.
   *
   * @returns A promise that resolves when the refetch is complete.
   */
  // eslint-disable-next-line @typescript-eslint/no-explicit-any
  refetch: () => Promise<any>;
  assets: Asset | undefined;
}

export enum FavoriteLimit {
  LimitExceed = 'Favorite report limit reached. Please remove an existing report before adding a new one.',
}
