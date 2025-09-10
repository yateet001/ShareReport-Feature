import { mergeStyles } from '@fluentui/react';

export const sidebarContainer = mergeStyles({
  width: '13%',
  backgroundColor: '#f5f5f5',
  borderRight: '1px solid #ccc',
  padding: '10px',
  boxSizing: 'border-box',
});

export const heading = mergeStyles({
  marginBottom: '30px',
  marginTop: '10px',
  fontSize: '16px',
  fontWeight: 600,
});

export const list = mergeStyles({
  listStyleType: 'none',
  padding: 0,
  margin: 0,
})

export const listItem = mergeStyles({
  padding: '8px',
  borderRadius: '4px',
  marginBottom: '5px',
  cursor: 'pointer',
});

export const selectedListItem = mergeStyles(listItem, {
  backgroundColor: '#e0f0e9',
});
