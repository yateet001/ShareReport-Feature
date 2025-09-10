import { mergeStyles } from '@fluentui/react';

export const topBarContainer = mergeStyles({
  height: '45px',
  backgroundColor: '#f8f9fa',
  borderBottom: '1px solid #ccc',
  display: 'flex',
  alignItems: 'center',
  padding: '0 12px',
  fontSize: '14px',
});

export const topBarItem = mergeStyles({
  marginRight: '18px',
  display: 'flex',
  alignItems: 'center',
  gap: '4px',
  cursor: 'pointer',
});
