// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ValidatePolicyResponseBody extends TeaModel {
    /**
     * <p>The list of issues found during policy validation.</p>
     */
    @NameInMap("Findings")
    public java.util.List<ValidatePolicyResponseBodyFindings> findings;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpbmRleCI6IjIifQ==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ValidatePolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ValidatePolicyResponseBody self = new ValidatePolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public ValidatePolicyResponseBody setFindings(java.util.List<ValidatePolicyResponseBodyFindings> findings) {
        this.findings = findings;
        return this;
    }
    public java.util.List<ValidatePolicyResponseBodyFindings> getFindings() {
        return this.findings;
    }

    public ValidatePolicyResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ValidatePolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ValidatePolicyResponseBodyFindings extends TeaModel {
        /**
         * <p>The type of the analysis result.</p>
         * 
         * <strong>example:</strong>
         * <p>Error</p>
         */
        @NameInMap("FindingType")
        public String findingType;

        /**
         * <p>The unique code of the issue that identifies the specific validation rule.</p>
         * 
         * <strong>example:</strong>
         * <p>INVALID_EFFECT</p>
         */
        @NameInMap("IssueCode")
        public String issueCode;

        /**
         * <p>The list of path locations of the issue in the policy document.</p>
         */
        @NameInMap("Paths")
        public java.util.List<String> paths;

        public static ValidatePolicyResponseBodyFindings build(java.util.Map<String, ?> map) throws Exception {
            ValidatePolicyResponseBodyFindings self = new ValidatePolicyResponseBodyFindings();
            return TeaModel.build(map, self);
        }

        public ValidatePolicyResponseBodyFindings setFindingType(String findingType) {
            this.findingType = findingType;
            return this;
        }
        public String getFindingType() {
            return this.findingType;
        }

        public ValidatePolicyResponseBodyFindings setIssueCode(String issueCode) {
            this.issueCode = issueCode;
            return this;
        }
        public String getIssueCode() {
            return this.issueCode;
        }

        public ValidatePolicyResponseBodyFindings setPaths(java.util.List<String> paths) {
            this.paths = paths;
            return this;
        }
        public java.util.List<String> getPaths() {
            return this.paths;
        }

    }

}
