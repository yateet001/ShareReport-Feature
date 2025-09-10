import { ApplicationInsights } from '@microsoft/applicationinsights-web';

// AppInsights object initialized with admin instrumentation key
const appInsights = new ApplicationInsights({
  config: {
    connectionString: import.meta.env.REACT_APP_INSIGHTS_CONNECTION_STRING,
    enableDebug: true,
  },
});
// let isInitialized = false;
// Add namespace for initialize function to load Application Insights instance if not already initialized
// eslint-disable-next-line @typescript-eslint/no-namespace
// export namespace TelemetryService {
//   export const initialize = () => {
//     if (!isInitialized) {
//       appInsights.loadAppInsights();
//       isInitialized = true;
//     }
//   };
// }

/**
 * enums defines of various severity level
 */

export default appInsights;
