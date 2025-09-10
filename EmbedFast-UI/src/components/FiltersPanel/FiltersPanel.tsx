import React from 'react';
import {
  filtersContainer,
  heading,
  searchInput,
  emptyText,
} from './FiltersPanel.style';

const FiltersPanel: React.FC = () => {
  return (
    <div className={filtersContainer}>
      <h4 className={heading}>Filters</h4>
      <input type="text" placeholder="Search" className={searchInput} />
      <p className={emptyText}>There aren't any filters to display.</p>
    </div>
  );
};

export default FiltersPanel;
