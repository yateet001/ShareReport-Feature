import React, { useRef } from "react";
import { PowerBIEmbed } from "powerbi-client-react";
import { models } from "powerbi-client";

export default function PowerBIReport() {
  const reportRef = useRef(null);

  // Hardcoded values (replace with your own)
  const embedConfig = {
    type: "report",
    id: "2b6d5e31-05be-4463-8f37-57984d3e2db9", // Loaded from .env
    //embedUrl: "https://app.powerbi.com/reportEmbed?reportId=40be6763-964c-4823-a83f-44f97e1efbb5&groupId=2250053a-0237-46f4-a32d-4c68766515c9&w=2&config=eyJjbHVzdGVyVXJsIjoiaHR0cHM6Ly9XQUJJLVdFU1QtVVMtRC1QUklNQVJZLXJlZGlyZWN0LmFuYWx5c2lzLndpbmRvd3MubmV0IiwiZW1iZWRGZWF0dXJlcyI6eyJ1c2FnZU1ldHJpY3NWTmV4dCI6dHJ1ZX19", // Loaded from .env
    embedUrl: "https://app.powerbi.com/reportEmbed?reportId=2b6d5e31-05be-4463-8f37-57984d3e2db9&groupId=a3c54767-eda7-46e1-9196-41912111d551&w=2&config=eyJjbHVzdGVyVXJsIjoiaHR0cHM6Ly9XQUJJLVdFU1QtVVMtRC1QUklNQVJZLXJlZGlyZWN0LmFuYWx5c2lzLndpbmRvd3MubmV0IiwiZW1iZWRGZWF0dXJlcyI6eyJ1c2FnZU1ldHJpY3NWTmV4dCI6dHJ1ZX19",
    accessToken: "H4sIAAAAAAAEACWUx66DRgBF_-VtiQSYMhApC2BoNmCaaTu6TRuaaVH-PU_J_qyOzr1__9jp2aG0-PnzB3ibUctScuD4zRI19AyPrcBAGQP28aXRy2FgezfzQZXfRPl0FJe6vLF6LLRQt6KHfVV6zYwSOPmddBgr8cgn2zAFeI8PIcI3HKjiMz_f_GwW87G5QPGL87M6TsJt5kNpK0m_kF20YXwnqNgHn7YonwaWr6ygYRdLyx6hyvhQ2skrOOLCzaAfmnGZftzD372bYEONn0N4Q8OLCTCsMHehROoIs0x8hpwkzR014nP1dbMbZm5iUpmPFOz7uztk-rai9QiAYX1zyCvUpOPTZ1zUr9Mh-1wMeCPEBZ1e3UNKQErSdpV7vxUGkeg3uFxbexr4Sdwb2kJ4Cpk4ExjkIHoFSJG4y6jzFeDD-CZ7A-efwUyJ4Wog0D8uJ-Oo4B1pcuvMJ0yUZzK5g-ABO1vE_vh8dFi7PTvwXp-_IDtPr5Z08N1s263KuklI-M6Q77iMAERYha-eI12nM15zn5744vMv9llG0v6MGvGYvEBfPkJfNopJAY8j6nRSp_SKk6iSv8bOsVohO5NNvZDeflmCiNI8mntyvWJj9VcLIymuS5QoiL0kjoWWiarenobtO-LPfe96fqapx5jpTMZ8aTuB9DCvgpUTYyJILXe5ymMLCCx_3zLcmSVf3i2w8DzXpEelGd6E2HK2LFPaMk8LWZ7fXpPQ6u_qWz-xezRG4lNJWGivo8CWQtiXAt8qKLnuDHXnoXhtcknpG8VkVCraAEls1Yxapgh6kIwyEjz6nFTIGprSL9lQF6-_fv74keZzXNGjPH_TtzM6vxkDkfhXvyVac1B2Y4zRs4ml6bPwrM74fn6aOihJMo7XcVN18Z5wfZh44nVCNTyysbzfCfNF1d_UjidNzSS15QYkxYudPCMk_rbKkTSGBJODmXaQ2qS8OHWsTz2vpAyGDVy0Dvj8so6ZvWhBFSlScN2lZH9Q_FsiUa9FQjXaT1jnpST581fIMRu7G0NopoAJ_Hh6zycFDYvmW7q8djloo2jlefX66pxtjpvkvtda3WxbKzBJs8p67D6d7i96voF9tqs846-6Y05EEhZ3MxEOC9OUzSgBm9PDgj34tjl_u0US4xEUyAE0jY-jPsqllvdlQoPG10QDNIXiKbPryf2v_zSf47uc9eDXsuZuurYirYcp9IUKN9yp__5PeZ96SNfvXP5i0Z3ZvIOJiSuLid3Ai0HKTX8-ciNm4E1lyiBi8rKg13iZKDuwLqcNlcXUljBOOViXDZ_u-AyWSLSXolqKIz-yq11g5ZMlH3iPcPWkxt90IzP14oGaF7LsBaPc3X4sa_GhoVDTculjkjiMATV9-o89Ju9toRJS9JO4Hx4n2R-YAx4wcIHogPXi5C9DWLnXTXCrPEEUaOKGKa31aV67KDb8npp-AGe3tlDmqSp31-V7n4dOW_ADN62_417i3pSOo8MtU3WUVb-5BtBpNxlpv15uR6vY3dq_8FDWbpl66B246pAEgEsi7vfSxKumNuKI8CWsJq9pPm4r_l6ucuYZE-sJ-TadX83__AsNNcPU7gUAAA==.eyJjbHVzdGVyVXJsIjoiaHR0cHM6Ly9XQUJJLVdFU1QtVVMtRC1QUklNQVJZLXJlZGlyZWN0LmFuYWx5c2lzLndpbmRvd3MubmV0IiwiZXhwIjoxNzU3MDU0Mjk1LCJhbGxvd0FjY2Vzc092ZXJQdWJsaWNJbnRlcm5ldCI6dHJ1ZX0=", // Loaded from .env
    tokenType: models.TokenType.Embed,
    settings: {
      panes: {
        filters: { visible: false },
        pageNavigation: { visible: true }
      }
    }
  };
  console.log(embedConfig);

  // Function to download JSON file
  const downloadMetadata = (data, filename = "report-metadata.json") => {
    const blob = new Blob([JSON.stringify(data, null, 2)], { type: "application/json" });
    const link = document.createElement("a");
    link.href = URL.createObjectURL(blob);
    link.download = filename;
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
  };

  // Fetch filters & slicers
  const getFiltersAndSlicers = async () => {
    if (reportRef.current) {
      try {
        // Get report-level filters
        const filters = await reportRef.current.getFilters();

        // Get pages & slicers
        const pages = await reportRef.current.getPages();
        let slicers = [];
        for (const page of pages) {
          const visuals = await page.getVisuals();
          visuals.forEach(v => {
            if (v.type === "slicer") {
              slicers.push({
                name: v.name,
                title: v.title,
                filters: v.filters
              });
            }
          });
        }

        const metadata = { filters, slicers };

        console.log("Metadata:", metadata);

        // Download metadata
        downloadMetadata(metadata);

      } catch (err) {
        console.error("Error fetching metadata:", err);
      }
    }
  };

  // Fetch all types of metadata
  const getAllMetadata = async () => {
    if (reportRef.current) {
      try {
        // Get report-level filters
        const filters = await reportRef.current.getFilters();
        // Get pages
        const pages = await reportRef.current.getPages();
        // Only include serializable properties for pages
        const pagesData = pages.map(page => ({
          name: page.name,
          displayName: page.displayName,
          isActive: page.isActive,
          visibility: page.visibility
        }));
        let slicers = [];
        let visuals = [];
        for (const page of pages) {
          const pageVisuals = await page.getVisuals();
          pageVisuals.forEach(v => {
            // Only include serializable properties
            const visualData = {
              page: page.name,
              name: v.name,
              title: v.title,
              type: v.type,
              filters: v.filters
            };
            visuals.push(visualData);
            if (v.type === "slicer") {
              slicers.push(visualData);
            }
          });
        }
        // Try to get dataset info (if supported)
        let dataset = null;
        if (reportRef.current.getDataset) {
          try {
            const ds = await reportRef.current.getDataset();
            // Only include serializable properties if available
            if (ds && typeof ds === 'object') {
              dataset = { ...ds };
            }
          } catch (e) {
            dataset = null;
          }
        }
        const metadata = { filters, slicers, pages: pagesData, visuals, dataset };
        console.log("All Metadata:", metadata);
        downloadMetadata(metadata, "all-report-metadata.json");
      } catch (err) {
        console.error("Error fetching all metadata:", err);
      }
    }
  };

  return (
    <div className="powerbi-report-container">
      <PowerBIEmbed
        embedConfig={embedConfig}
        cssClassName={"report-style-class"}
        getEmbeddedComponent={(embeddedReport) => {
          reportRef.current = embeddedReport;
        }}
        title="Power BI Report"
      />

      <div className="download-buttons-container">
        <button
          onClick={getFiltersAndSlicers}
        >
          Download Filters & Slicers Metadata
        </button>
        <button
          onClick={getAllMetadata}
        >
          Download All Report Metadata
        </button>
      </div>
    </div>
  );
}
