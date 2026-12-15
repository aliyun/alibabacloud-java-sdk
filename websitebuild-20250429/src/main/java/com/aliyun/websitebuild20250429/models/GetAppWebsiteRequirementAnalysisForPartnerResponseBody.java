// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAppWebsiteRequirementAnalysisForPartnerResponseBody extends TeaModel {
    /**
     * <p>The website requirement analysis result, which includes the analysis status. When the analysis is complete, the requirement analysis content and input revision identifier are returned.</p>
     */
    @NameInMap("Module")
    public GetAppWebsiteRequirementAnalysisForPartnerResponseBodyModule module;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-1234-1234-1234-123456789ABC</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAppWebsiteRequirementAnalysisForPartnerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAppWebsiteRequirementAnalysisForPartnerResponseBody self = new GetAppWebsiteRequirementAnalysisForPartnerResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAppWebsiteRequirementAnalysisForPartnerResponseBody setModule(GetAppWebsiteRequirementAnalysisForPartnerResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public GetAppWebsiteRequirementAnalysisForPartnerResponseBodyModule getModule() {
        return this.module;
    }

    public GetAppWebsiteRequirementAnalysisForPartnerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAppWebsiteRequirementAnalysisForPartnerResponseBodyModule extends TeaModel {
        /**
         * <p>The Markdown content of the website requirement analysis for the original customer website building conversation. This field is returned only when the status is READY.</p>
         * 
         * <strong>example:</strong>
         * <p>Build a corporate website to showcase products and contact information</p>
         */
        @NameInMap("AnalysisDetail")
        public String analysisDetail;

        /**
         * <p>The analysis status. Valid values:</p>
         * <ul>
         * <li>READY: The analysis is completed.</li>
         * <li>EMPTY: No customer history is available.</li>
         * <li>PENDING: The analysis is in progress. You can query the same instance later.</li>
         * <li>FAILED: The analysis failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("AnalysisStatus")
        public String analysisStatus;

        /**
         * <p>The customer input revision identifier. This field is returned only when the status is READY.</p>
         * 
         * <strong>example:</strong>
         * <p>rev-1</p>
         */
        @NameInMap("InputRevision")
        public String inputRevision;

        public static GetAppWebsiteRequirementAnalysisForPartnerResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            GetAppWebsiteRequirementAnalysisForPartnerResponseBodyModule self = new GetAppWebsiteRequirementAnalysisForPartnerResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public GetAppWebsiteRequirementAnalysisForPartnerResponseBodyModule setAnalysisDetail(String analysisDetail) {
            this.analysisDetail = analysisDetail;
            return this;
        }
        public String getAnalysisDetail() {
            return this.analysisDetail;
        }

        public GetAppWebsiteRequirementAnalysisForPartnerResponseBodyModule setAnalysisStatus(String analysisStatus) {
            this.analysisStatus = analysisStatus;
            return this;
        }
        public String getAnalysisStatus() {
            return this.analysisStatus;
        }

        public GetAppWebsiteRequirementAnalysisForPartnerResponseBodyModule setInputRevision(String inputRevision) {
            this.inputRevision = inputRevision;
            return this;
        }
        public String getInputRevision() {
            return this.inputRevision;
        }

    }

}
