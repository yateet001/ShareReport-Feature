import { getFocusStyle, getTheme, mergeStyleSets } from '@fluentui/react';

export const theme = getTheme();
export const { palette } = theme;
export const classNames = mergeStyleSets({
  container: {
    overflow: 'auto',
    marginTop: 20,
    fontWeight: 400,
  },
  itemCell: [
    getFocusStyle(theme, { inset: -1 }),
    {
      padding: '10px 14px 10px 24px',
      boxSizing: 'border-box',
      display: 'flex',
      cursor: 'pointer',
      width: '100%',
      alignItems: 'center',
      justifyContent: 'space-between',
      selectors: {
        '&:hover': { background: palette.neutralLight },
      },
    },
  ],
  itemContent: {
    overflow: 'hidden',
    flexGrow: 1,
    display: 'flex',
    justifyContent: 'space-between',
  },
  itemName: {
    fontSize: 14,
    fontWeight: 500,
  },
});

export const favoriteLimit = {
  marginBottom: '0px',
  backgroundColor: '#ffcccc',
  padding: '20px',
  marginTop: '0.5px',
  boxShadow: '0px 3px 8px rgba(0, 0, 0, 0.1)',
  width: 'calc(100%)',
  height: 10,
  justifyContent: 'space-around',
};

export const iconStyle = {
  cursor: 'pointer',
  marginLeft: '11px',
};
