import React, { useState } from 'react';
import {
  MdFullscreen,
  MdFileUpload,
  MdShare,
  MdNotifications,
  MdVisibility,
  MdBookmark,
  MdPalette,
  MdInfo,
  MdEdit,
  MdStar,
} from 'react-icons/md';
import ExportModal from '../Export/ExportModal';
import { useFullscreen } from '../../hooks/useFullscreen';
import { topBarContainer, topBarItem } from './TopBar.style';

const TopBar: React.FC = () => {
  const { toggleFullscreen } = useFullscreen();
  const [isExportOpen, setIsExportOpen] = useState(false);
  return (
    <>
      <div className={topBarContainer}>
        <span className={topBarItem} onClick={toggleFullscreen}>
          <MdFullscreen /> Full Screen
        </span>
        <span className={topBarItem} onClick={() => setIsExportOpen(true)}>
          <MdFileUpload /> Export
        </span>
        <span className={topBarItem}>
          <MdShare /> Share
        </span>
        <span className={topBarItem}>
          <MdNotifications /> Subscribe
        </span>
        <span className={topBarItem}>
          <MdVisibility /> View
        </span>
        <span className={topBarItem}>
          <MdBookmark /> Bookmarks
        </span>
        <span className={topBarItem}>
          <MdPalette /> Themes
        </span>
        <span className={topBarItem}>
          <MdInfo /> Info
        </span>
        <span className={topBarItem}>
          <MdEdit /> Edit
        </span>
        <span className={topBarItem}>
          <MdStar /> Favorite
        </span>
      </div>
      <ExportModal isOpen={isExportOpen} onClose={() => setIsExportOpen(false)} />
    </>

  );
};

export default TopBar;
