import React from "react";
import Sidebar from "./components/Sidebar/Sidebar";
import TopBar from "./components/TopBar/TopBar";
import FiltersPanel from "./components/FiltersPanel/FiltersPanel";
import MainContent from "./components/MainContent/MainContent";
import { appContainer, bodyContainer } from "./App.style";

const App: React.FC = () => {
  return (
    <div className={appContainer}>
      <TopBar />
      <div className={bodyContainer}>
        <Sidebar />
        <MainContent />
        <FiltersPanel />
      </div>
    </div>
  );
};

export default App;
