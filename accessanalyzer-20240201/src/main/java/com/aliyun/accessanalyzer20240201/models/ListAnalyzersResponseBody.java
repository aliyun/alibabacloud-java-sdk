// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ListAnalyzersResponseBody extends TeaModel {
    /**
     * <p>The list of analyzer summary information.</p>
     */
    @NameInMap("Analyzers")
    public java.util.List<ListAnalyzersResponseBodyAnalyzers> analyzers;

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

    public static ListAnalyzersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAnalyzersResponseBody self = new ListAnalyzersResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAnalyzersResponseBody setAnalyzers(java.util.List<ListAnalyzersResponseBodyAnalyzers> analyzers) {
        this.analyzers = analyzers;
        return this;
    }
    public java.util.List<ListAnalyzersResponseBodyAnalyzers> getAnalyzers() {
        return this.analyzers;
    }

    public ListAnalyzersResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAnalyzersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAnalyzersResponseBodyAnalyzersAnalyzerError extends TeaModel {
        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>RESOURCE_DIRECTORY_DELETED</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>The resource directory is not enabled.</p>
         */
        @NameInMap("Message")
        public String message;

        public static ListAnalyzersResponseBodyAnalyzersAnalyzerError build(java.util.Map<String, ?> map) throws Exception {
            ListAnalyzersResponseBodyAnalyzersAnalyzerError self = new ListAnalyzersResponseBodyAnalyzersAnalyzerError();
            return TeaModel.build(map, self);
        }

        public ListAnalyzersResponseBodyAnalyzersAnalyzerError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public ListAnalyzersResponseBodyAnalyzersAnalyzerError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class ListAnalyzersResponseBodyAnalyzersLastAnalyzedResource extends TeaModel {
        /**
         * <p>The time when the last analysis was run. The time format is ISO 8601, and the time zone is UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-01T10:00:00Z</p>
         */
        @NameInMap("AnalyzedTime")
        public String analyzedTime;

        /**
         * <p>The ARN of the last resource analyzed by the analyzer.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:oss:oss-cn-hangzhou:1234567890:my-bucket</p>
         */
        @NameInMap("ResourceArn")
        public String resourceArn;

        public static ListAnalyzersResponseBodyAnalyzersLastAnalyzedResource build(java.util.Map<String, ?> map) throws Exception {
            ListAnalyzersResponseBodyAnalyzersLastAnalyzedResource self = new ListAnalyzersResponseBodyAnalyzersLastAnalyzedResource();
            return TeaModel.build(map, self);
        }

        public ListAnalyzersResponseBodyAnalyzersLastAnalyzedResource setAnalyzedTime(String analyzedTime) {
            this.analyzedTime = analyzedTime;
            return this;
        }
        public String getAnalyzedTime() {
            return this.analyzedTime;
        }

        public ListAnalyzersResponseBodyAnalyzersLastAnalyzedResource setResourceArn(String resourceArn) {
            this.resourceArn = resourceArn;
            return this;
        }
        public String getResourceArn() {
            return this.resourceArn;
        }

    }

    public static class ListAnalyzersResponseBodyAnalyzers extends TeaModel {
        /**
         * <p>The analyzer fault message.</p>
         */
        @NameInMap("AnalyzerError")
        public ListAnalyzersResponseBodyAnalyzersAnalyzerError analyzerError;

        /**
         * <p>The ARN of the analyzer.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:accessanalyzer:cn-hangzhou:1234567890:Analyzer/MyAnalyzer</p>
         */
        @NameInMap("Arn")
        public String arn;

        /**
         * <p>The creation time. The time format is ISO 8601, and the time zone is UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-02-01T08:00:00Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The last resource analyzed by the analyzer.</p>
         */
        @NameInMap("LastAnalyzedResource")
        public ListAnalyzersResponseBodyAnalyzersLastAnalyzedResource lastAnalyzedResource;

        /**
         * <p>The name of the analyzer.</p>
         * 
         * <strong>example:</strong>
         * <p>MyAnalyzer</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The scan scope of the analyzer.</p>
         * 
         * <strong>example:</strong>
         * <p>ResourceDirectory</p>
         */
        @NameInMap("Scope")
        public String scope;

        /**
         * <p>The current status of the analyzer.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The type of the analyzer.</p>
         * 
         * <strong>example:</strong>
         * <p>ExternalAccess</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListAnalyzersResponseBodyAnalyzers build(java.util.Map<String, ?> map) throws Exception {
            ListAnalyzersResponseBodyAnalyzers self = new ListAnalyzersResponseBodyAnalyzers();
            return TeaModel.build(map, self);
        }

        public ListAnalyzersResponseBodyAnalyzers setAnalyzerError(ListAnalyzersResponseBodyAnalyzersAnalyzerError analyzerError) {
            this.analyzerError = analyzerError;
            return this;
        }
        public ListAnalyzersResponseBodyAnalyzersAnalyzerError getAnalyzerError() {
            return this.analyzerError;
        }

        public ListAnalyzersResponseBodyAnalyzers setArn(String arn) {
            this.arn = arn;
            return this;
        }
        public String getArn() {
            return this.arn;
        }

        public ListAnalyzersResponseBodyAnalyzers setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public ListAnalyzersResponseBodyAnalyzers setLastAnalyzedResource(ListAnalyzersResponseBodyAnalyzersLastAnalyzedResource lastAnalyzedResource) {
            this.lastAnalyzedResource = lastAnalyzedResource;
            return this;
        }
        public ListAnalyzersResponseBodyAnalyzersLastAnalyzedResource getLastAnalyzedResource() {
            return this.lastAnalyzedResource;
        }

        public ListAnalyzersResponseBodyAnalyzers setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAnalyzersResponseBodyAnalyzers setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

        public ListAnalyzersResponseBodyAnalyzers setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListAnalyzersResponseBodyAnalyzers setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
