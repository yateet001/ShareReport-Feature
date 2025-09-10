import { mergeStyles } from '@fluentui/react';

export const appContainer = mergeStyles({
  display: 'flex',
  flexDirection: 'column',
  height: '100vh',
  width: '100vw',       
  overflow: 'hidden',   
});

export const bodyContainer = mergeStyles({
  display: 'flex',
  flex: 1,
  width: '100%',      
});

export interface ReportResult {
  assetId: string;
  assetName: string;
  assetType: string;
  datasetId: string;
  embedUrl: string;
  isEffectiveIdentityRequired?: boolean;
  isEffectiveIdentityRolesRequired?: boolean;
  reportType: string;
  rolesSupported?: string;
  tenantAssetId: string;
  bindedDatasetId?: string;
  tenantId: string;
  reportPages?: IReportPage[];
  webUrl: string;
  roleName: string;
  canCreate: boolean;
  canEdit: boolean;
  canExport: boolean;
  canView: boolean;
  //reportParameter?: IParameterMapping[];
  createdOn?: string;
  createdBy?: string;
  modifiedOn?: string;
  modifiedBy?: string;
  isReportTemplate?: boolean;
}

export interface IReportPage {
  name: string;
  displayName: string;
  order: number;
}