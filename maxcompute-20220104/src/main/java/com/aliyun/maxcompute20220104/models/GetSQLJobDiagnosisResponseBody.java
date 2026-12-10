// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetSQLJobDiagnosisResponseBody extends TeaModel {
    /**
     * <p>The diagnostic results of the SQL job.</p>
     */
    @NameInMap("data")
    public GetSQLJobDiagnosisResponseBodyData data;

    /**
     * <p>The error code. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>NO_PERMISSION</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code in the response body. This parameter is empty if the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetSQLJobDiagnosisResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSQLJobDiagnosisResponseBody self = new GetSQLJobDiagnosisResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSQLJobDiagnosisResponseBody setData(GetSQLJobDiagnosisResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetSQLJobDiagnosisResponseBodyData getData() {
        return this.data;
    }

    public GetSQLJobDiagnosisResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetSQLJobDiagnosisResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetSQLJobDiagnosisResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetSQLJobDiagnosisResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetSQLJobDiagnosisResponseBodyDataSceneResults extends TeaModel {
        /**
         * <p>The detailed diagnostic description for the current scenario.</p>
         * 
         * <strong>example:</strong>
         * <p>The column example_column cannot be parsed. Check whether the column exists and whether the column name in the query statement is correct</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The parameters of the diagnostic scenario. The key is the parameter name of the description template, and the value is the text used for display.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("params")
        public java.util.Map<String, String> params;

        /**
         * <p>The display name of the diagnostic scenario.</p>
         * 
         * <strong>example:</strong>
         * <p>Syntax parsing exception</p>
         */
        @NameInMap("scene")
        public String scene;

        /**
         * <p>The identifier of the job diagnostic scenario.</p>
         * 
         * <strong>example:</strong>
         * <p>SemanticAnalysisException</p>
         */
        @NameInMap("sceneTag")
        public String sceneTag;

        /**
         * <p>The summary of the diagnostic results for the current scenario.</p>
         * 
         * <strong>example:</strong>
         * <p>ODPS-0130071: Semantic analysis exception - column example_column cannot be resolved</p>
         */
        @NameInMap("summary")
        public String summary;

        /**
         * <p>The type of the diagnostic scenario, such as WARNING or ERROR.</p>
         * 
         * <strong>example:</strong>
         * <p>WARNING</p>
         */
        @NameInMap("type")
        public String type;

        public static GetSQLJobDiagnosisResponseBodyDataSceneResults build(java.util.Map<String, ?> map) throws Exception {
            GetSQLJobDiagnosisResponseBodyDataSceneResults self = new GetSQLJobDiagnosisResponseBodyDataSceneResults();
            return TeaModel.build(map, self);
        }

        public GetSQLJobDiagnosisResponseBodyDataSceneResults setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetSQLJobDiagnosisResponseBodyDataSceneResults setParams(java.util.Map<String, String> params) {
            this.params = params;
            return this;
        }
        public java.util.Map<String, String> getParams() {
            return this.params;
        }

        public GetSQLJobDiagnosisResponseBodyDataSceneResults setScene(String scene) {
            this.scene = scene;
            return this;
        }
        public String getScene() {
            return this.scene;
        }

        public GetSQLJobDiagnosisResponseBodyDataSceneResults setSceneTag(String sceneTag) {
            this.sceneTag = sceneTag;
            return this;
        }
        public String getSceneTag() {
            return this.sceneTag;
        }

        public GetSQLJobDiagnosisResponseBodyDataSceneResults setSummary(String summary) {
            this.summary = summary;
            return this;
        }
        public String getSummary() {
            return this.summary;
        }

        public GetSQLJobDiagnosisResponseBodyDataSceneResults setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetSQLJobDiagnosisResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the diagnosed job instance.</p>
         * 
         * <strong>example:</strong>
         * <p>20250101000000000g0000000001</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The real-time diagnostic task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>5f6db3ed-0331-30a1-b657-b64621d1eb15</p>
         */
        @NameInMap("jobInsightId")
        public String jobInsightId;

        /**
         * <p>The name of the project to which the diagnosed job belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>The list of results for job diagnostic scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("sceneResults")
        public java.util.List<GetSQLJobDiagnosisResponseBodyDataSceneResults> sceneResults;

        public static GetSQLJobDiagnosisResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetSQLJobDiagnosisResponseBodyData self = new GetSQLJobDiagnosisResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetSQLJobDiagnosisResponseBodyData setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public GetSQLJobDiagnosisResponseBodyData setJobInsightId(String jobInsightId) {
            this.jobInsightId = jobInsightId;
            return this;
        }
        public String getJobInsightId() {
            return this.jobInsightId;
        }

        public GetSQLJobDiagnosisResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetSQLJobDiagnosisResponseBodyData setSceneResults(java.util.List<GetSQLJobDiagnosisResponseBodyDataSceneResults> sceneResults) {
            this.sceneResults = sceneResults;
            return this;
        }
        public java.util.List<GetSQLJobDiagnosisResponseBodyDataSceneResults> getSceneResults() {
            return this.sceneResults;
        }

    }

}
