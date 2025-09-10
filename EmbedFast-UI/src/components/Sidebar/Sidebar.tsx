import React from 'react';
import {
  sidebarContainer,
  heading,
  list,
  listItem,
  selectedListItem,
} from './Sidebar.style';

const Sidebar: React.FC = () => {
  return (
    <div className={sidebarContainer}>
      <h4 className={heading}>Pages</h4>
      <ul className={list}>
        <li className={selectedListItem}>Page 1</li>
        <li className={listItem}>Page 2</li>
        <li className={listItem}>Page 3</li>
      </ul>
    </div>
  );
};

export default Sidebar;
