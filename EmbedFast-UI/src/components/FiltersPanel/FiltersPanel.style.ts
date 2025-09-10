import { mergeStyles } from '@fluentui/react';

export const filtersContainer = mergeStyles({
  width: '200px',
  backgroundColor: '#f5f5f5',
  borderLeft: '1px solid #ccc',
  padding: '15px',
  boxSizing: 'border-box',
});

export const heading = mergeStyles({
  marginBottom: '10px',
  fontSize: '16px',
  fontWeight: 600,
});

export const searchInput = mergeStyles({
  width: '100%',
  padding: '6px 10px',
  marginBottom: '15px',
  border: '1px solid #ccc',
  borderRadius: '4px',
  fontSize: '14px',
  outline: 'none',
});

export const emptyText = mergeStyles({
  fontSize: '14px',
  color: '#777',
});
