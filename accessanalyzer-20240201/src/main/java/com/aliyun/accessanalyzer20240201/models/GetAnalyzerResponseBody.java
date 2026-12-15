// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetAnalyzerResponseBody extends TeaModel {
    /**
     * <p>The Analyzer information.</p>
     */
    @NameInMap("Analyzer")
    public GetAnalyzerResponseBodyAnalyzer analyzer;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>29DC0726-CDA5-5D68-9723-5F3A044CB8ED</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAnalyzerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAnalyzerResponseBody self = new GetAnalyzerResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAnalyzerResponseBody setAnalyzer(GetAnalyzerResponseBodyAnalyzer analyzer) {
        this.analyzer = analyzer;
        return this;
    }
    public GetAnalyzerResponseBodyAnalyzer getAnalyzer() {
        return this.analyzer;
    }

    public GetAnalyzerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAnalyzerResponseBodyAnalyzerAnalyzerError extends TeaModel {
        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>DELEGATED_ADMINISTRATOR_DEREGISTERED</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Access denied</p>
         */
        @NameInMap("Message")
        public String message;

        public static GetAnalyzerResponseBodyAnalyzerAnalyzerError build(java.util.Map<String, ?> map) throws Exception {
            GetAnalyzerResponseBodyAnalyzerAnalyzerError self = new GetAnalyzerResponseBodyAnalyzerAnalyzerError();
            return TeaModel.build(map, self);
        }

        public GetAnalyzerResponseBodyAnalyzerAnalyzerError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetAnalyzerResponseBodyAnalyzerAnalyzerError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class GetAnalyzerResponseBodyAnalyzerConfigurationOverPrivilegedConfiguration extends TeaModel {
        /**
         * <p>The time period used to calculate unused access.</p>
         * 
         * <strong>example:</strong>
         * <p>90</p>
         */
        @NameInMap("UnusedAccessAge")
        public Integer unusedAccessAge;

        public static GetAnalyzerResponseBodyAnalyzerConfigurationOverPrivilegedConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetAnalyzerResponseBodyAnalyzerConfigurationOverPrivilegedConfiguration self = new GetAnalyzerResponseBodyAnalyzerConfigurationOverPrivilegedConfiguration();
            return TeaModel.build(map, self);
        }

        public GetAnalyzerResponseBodyAnalyzerConfigurationOverPrivilegedConfiguration setUnusedAccessAge(Integer unusedAccessAge) {
            this.unusedAccessAge = unusedAccessAge;
            return this;
        }
        public Integer getUnusedAccessAge() {
            return this.unusedAccessAge;
        }

    }

    public static class GetAnalyzerResponseBodyAnalyzerConfiguration extends TeaModel {
        /**
         * <p>The configuration for the OverPrivileged type.</p>
         */
        @NameInMap("OverPrivilegedConfiguration")
        public GetAnalyzerResponseBodyAnalyzerConfigurationOverPrivilegedConfiguration overPrivilegedConfiguration;

        public static GetAnalyzerResponseBodyAnalyzerConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetAnalyzerResponseBodyAnalyzerConfiguration self = new GetAnalyzerResponseBodyAnalyzerConfiguration();
            return TeaModel.build(map, self);
        }

        public GetAnalyzerResponseBodyAnalyzerConfiguration setOverPrivilegedConfiguration(GetAnalyzerResponseBodyAnalyzerConfigurationOverPrivilegedConfiguration overPrivilegedConfiguration) {
            this.overPrivilegedConfiguration = overPrivilegedConfiguration;
            return this;
        }
        public GetAnalyzerResponseBodyAnalyzerConfigurationOverPrivilegedConfiguration getOverPrivilegedConfiguration() {
            return this.overPrivilegedConfiguration;
        }

    }

    public static class GetAnalyzerResponseBodyAnalyzerLastAnalyzedResource extends TeaModel {
        /**
         * <p>The time when the analysis was last run. The time is in ISO 8601 format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-18T08:07:24Z</p>
         */
        @NameInMap("AnalyzedTime")
        public String analyzedTime;

        /**
         * <p>The ARN of the most recent resource analyzed by the Analyzer.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1944809621972557:role/testrole</p>
         */
        @NameInMap("ResourceArn")
        public String resourceArn;

        public static GetAnalyzerResponseBodyAnalyzerLastAnalyzedResource build(java.util.Map<String, ?> map) throws Exception {
            GetAnalyzerResponseBodyAnalyzerLastAnalyzedResource self = new GetAnalyzerResponseBodyAnalyzerLastAnalyzedResource();
            return TeaModel.build(map, self);
        }

        public GetAnalyzerResponseBodyAnalyzerLastAnalyzedResource setAnalyzedTime(String analyzedTime) {
            this.analyzedTime = analyzedTime;
            return this;
        }
        public String getAnalyzedTime() {
            return this.analyzedTime;
        }

        public GetAnalyzerResponseBodyAnalyzerLastAnalyzedResource setResourceArn(String resourceArn) {
            this.resourceArn = resourceArn;
            return this;
        }
        public String getResourceArn() {
            return this.resourceArn;
        }

    }

    public static class GetAnalyzerResponseBodyAnalyzer extends TeaModel {
        /**
         * <p>The fault error message of the Analyzer.</p>
         */
        @NameInMap("AnalyzerError")
        public GetAnalyzerResponseBodyAnalyzerAnalyzerError analyzerError;

        /**
         * <p>The ARN of the Analyzer.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:accessanalyzer:cn-hangzhou:123456789012:analyzer/analyser1</p>
         */
        @NameInMap("Arn")
        public String arn;

        /**
         * <p>The configuration of the Analyzer instance.</p>
         */
        @NameInMap("Configuration")
        public GetAnalyzerResponseBodyAnalyzerConfiguration configuration;

        /**
         * <p>The creation time. The time is in ISO 8601 format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-18T08:07:24Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The most recent resource analyzed by the Analyzer.</p>
         */
        @NameInMap("LastAnalyzedResource")
        public GetAnalyzerResponseBodyAnalyzerLastAnalyzedResource lastAnalyzedResource;

        /**
         * <p>The Analyzer name.</p>
         * 
         * <strong>example:</strong>
         * <p>analyzer1</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The scan scope of the Analyzer. Valid values:</p>
         * <ul>
         * <li>Account: account.</li>
         * <li>ResourceDirectory: resource directory.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Account</p>
         */
        @NameInMap("Scope")
        public String scope;

        /**
         * <p>The status of the Analyzer. Valid values:</p>
         * <ul>
         * <li>Active: Running.</li>
         * <li>Creating: Being created.</li>
         * <li>Failed: Failed.</li>
         * <li>Disabled: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The type of the Analyzer. Valid values:</p>
         * <ul>
         * <li>ExternalAccess: external access.</li>
         * <li>OverPrivileged: over-privileged.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ExternalAccess</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetAnalyzerResponseBodyAnalyzer build(java.util.Map<String, ?> map) throws Exception {
            GetAnalyzerResponseBodyAnalyzer self = new GetAnalyzerResponseBodyAnalyzer();
            return TeaModel.build(map, self);
        }

        public GetAnalyzerResponseBodyAnalyzer setAnalyzerError(GetAnalyzerResponseBodyAnalyzerAnalyzerError analyzerError) {
            this.analyzerError = analyzerError;
            return this;
        }
        public GetAnalyzerResponseBodyAnalyzerAnalyzerError getAnalyzerError() {
            return this.analyzerError;
        }

        public GetAnalyzerResponseBodyAnalyzer setArn(String arn) {
            this.arn = arn;
            return this;
        }
        public String getArn() {
            return this.arn;
        }

        public GetAnalyzerResponseBodyAnalyzer setConfiguration(GetAnalyzerResponseBodyAnalyzerConfiguration configuration) {
            this.configuration = configuration;
            return this;
        }
        public GetAnalyzerResponseBodyAnalyzerConfiguration getConfiguration() {
            return this.configuration;
        }

        public GetAnalyzerResponseBodyAnalyzer setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public GetAnalyzerResponseBodyAnalyzer setLastAnalyzedResource(GetAnalyzerResponseBodyAnalyzerLastAnalyzedResource lastAnalyzedResource) {
            this.lastAnalyzedResource = lastAnalyzedResource;
            return this;
        }
        public GetAnalyzerResponseBodyAnalyzerLastAnalyzedResource getLastAnalyzedResource() {
            return this.lastAnalyzedResource;
        }

        public GetAnalyzerResponseBodyAnalyzer setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAnalyzerResponseBodyAnalyzer setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

        public GetAnalyzerResponseBodyAnalyzer setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetAnalyzerResponseBodyAnalyzer setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
