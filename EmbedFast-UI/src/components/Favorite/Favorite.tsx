import { useState } from 'react';
import { FocusZone, FocusZoneDirection } from '@fluentui/react/lib/FocusZone';
import { Icon } from '@fluentui/react/lib/Icon';
import { IconButton } from '@fluentui/react/lib/Button';
import { List } from '@fluentui/react/lib/List';
import { Panel, PanelType } from '@fluentui/react/lib/Panel';
import { Stack } from '@fluentui/react/lib/Stack';
import { Text } from '@fluentui/react/lib/Text';
import { FavoriteLimit, IFavoritePanelProp } from './Favorite.types';
import { classNames, favoriteLimit, iconStyle } from './Favorite.styles';
import { IFavoriteReport } from '../../Store/APIcalls.types';
import { IconName } from '../../helpers/IconName';

/**
 * Component to display and manage favorite reports.
 *
 * @param props - Props for the Favorite component.
 * @returns The Favorite component.
 */
export default function Favorite(props: IFavoritePanelProp) {
  const [errorMessage, setErrorMessage] = useState<string | undefined>(FavoriteLimit.LimitExceed);

  /**
   * Renders a cell in the favorite reports list.
   *
   * @param item - The report ID or undefined.
   * @returns JSX.Element representing a single cell.
   */
  const onRenderCell = (item: string | undefined): React.ReactNode => {
    const findReport = (reportId: string) => {
      return props.assets?.reports.find(report => report.assetId === reportId)?.assetName;
    };
    return (
      <Stack horizontal>
        <Stack horizontal className={classNames.itemCell}>
          <div
            style={{
              fontSize: 14,
              fontWeight: 500,
              whiteSpace: 'nowrap',
              textOverflow: 'ellipsis',
              overflow: 'hidden',
              maxWidth: 300,
            }}>
            {item && findReport(item)}
          </div>
          <IconButton
            iconProps={{
              iconName: 'FavoriteStarFill',
              style: {
                display: 'flex',
                color: 'black',
              },
            }}
            disabled={props.isUserDetailsLoading || props.isFavoriteReportLoading}
            onClick={async () => {
              setErrorMessage('');
              const obj = {
                defaultTenant: props.userDetails?.preferences.defaultTenant,
                favorite: [
                  {
                    tenantId: props.userDetails?.preferences.defaultTenant,
                    favoriteReport: item,
                  },
                ],
              } as IFavoriteReport;
              const FavoriteObj = {
                defaultTenant: props.userDetails?.preferences.defaultTenant,
                favorite: [
                  {
                    tenantId: props.userDetails?.preferences.defaultTenant,
                    favoriteReport: props.selectedReport.assetId,
                  },
                ],
              } as IFavoriteReport;
              props.updateFavoriteReportAPI(obj).then(() => {
                props.setIsFavoritePanelOpen(!props.isFavoritePanelOpen);
                props.setIsFavoriteIconDisable(false);
                props.updateFavoriteReportAPI(FavoriteObj).finally(() => {
                  props.refetch();
                });
              });
            }}
          />
        </Stack>
      </Stack>
    );
  };
  return (
    <>
      <Panel
        headerText={'Favorites'}
        isBlocking={true}
        isOpen={props.isFavoritePanelOpen}
        isLightDismiss={true}
        overlayProps={{
          styles: {
            root: {
              marginTop: '62px',
            },
          },
        }}
        onDismiss={() => {
          props.setIsFavoritePanelOpen(!props.isFavoritePanelOpen);
        }}
        type={PanelType.custom}
        customWidth="400px"
        closeButtonAriaLabel={'Close'}
        styles={{
          main: { top: 62 },
          content: { padding: 0, fontWeight: 900 },
        }}>
        {errorMessage && (
          <Stack horizontal verticalAlign="center" style={favoriteLimit}>
            <Text style={{ color: '#ff0000', fontSize: 11, width: '90%', marginLeft: '4px' }}>
              {FavoriteLimit.LimitExceed}
            </Text>
            <Icon
              iconName={IconName.Cancel}
              title={'Close'}
              onClick={() => {
                setErrorMessage('');
              }}
              style={iconStyle}
            />
          </Stack>
        )}
        <Stack
          styles={{ root: { margin: '20px 24px 10px, 0px', width: '100%', overflow: 'auto' } }}>
          <FocusZone direction={FocusZoneDirection.vertical}>
            <List
              items={
                props.userDetails?.preferences?.favorite?.[
                  props.userDetails.preferences.defaultTenant
                ]
              }
              onRenderCell={onRenderCell}
              key={(props.isUserDetailsLoading || props.isFavoriteReportLoading).toString()}
            />
          </FocusZone>
        </Stack>
      </Panel>
      ;
    </>
  );
}
