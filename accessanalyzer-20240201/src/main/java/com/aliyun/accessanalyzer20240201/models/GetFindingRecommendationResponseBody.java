// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetFindingRecommendationResponseBody extends TeaModel {
    /**
     * <p>The time when the recommendation was completed.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-03-01T10:00:05Z16Z</p>
     */
    @NameInMap("CompletedTime")
    public String completedTime;

    /**
     * <p>The error message of the recommendation fault.</p>
     */
    @NameInMap("Error")
    public GetFindingRecommendationResponseBodyError error;

    /**
     * <p>The pagination token. This value is returned when more steps are available and can be used in the next request.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpbmRleCI6IjIifQ==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The type of the recommendation.</p>
     * 
     * <strong>example:</strong>
     * <p>OverPrivilegedRecommendation</p>
     */
    @NameInMap("RecommendationType")
    public String recommendationType;

    /**
     * <p>The list of recommended steps.</p>
     */
    @NameInMap("RecommendedSteps")
    public java.util.List<GetFindingRecommendationResponseBodyRecommendedSteps> recommendedSteps;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ARN of the resource analyzed in the finding.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890:user/testuser</p>
     */
    @NameInMap("ResourceArn")
    public String resourceArn;

    /**
     * <p>The time when the recommendation was generated. The time is in ISO 8601 format and in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-03-01T10:00:00Z</p>
     */
    @NameInMap("StartedTime")
    public String startedTime;

    /**
     * <p>The current status of the governance recommendation.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCEEDED</p>
     */
    @NameInMap("Status")
    public String status;

    public static GetFindingRecommendationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetFindingRecommendationResponseBody self = new GetFindingRecommendationResponseBody();
        return TeaModel.build(map, self);
    }

    public GetFindingRecommendationResponseBody setCompletedTime(String completedTime) {
        this.completedTime = completedTime;
        return this;
    }
    public String getCompletedTime() {
        return this.completedTime;
    }

    public GetFindingRecommendationResponseBody setError(GetFindingRecommendationResponseBodyError error) {
        this.error = error;
        return this;
    }
    public GetFindingRecommendationResponseBodyError getError() {
        return this.error;
    }

    public GetFindingRecommendationResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public GetFindingRecommendationResponseBody setRecommendationType(String recommendationType) {
        this.recommendationType = recommendationType;
        return this;
    }
    public String getRecommendationType() {
        return this.recommendationType;
    }

    public GetFindingRecommendationResponseBody setRecommendedSteps(java.util.List<GetFindingRecommendationResponseBodyRecommendedSteps> recommendedSteps) {
        this.recommendedSteps = recommendedSteps;
        return this;
    }
    public java.util.List<GetFindingRecommendationResponseBodyRecommendedSteps> getRecommendedSteps() {
        return this.recommendedSteps;
    }

    public GetFindingRecommendationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetFindingRecommendationResponseBody setResourceArn(String resourceArn) {
        this.resourceArn = resourceArn;
        return this;
    }
    public String getResourceArn() {
        return this.resourceArn;
    }

    public GetFindingRecommendationResponseBody setStartedTime(String startedTime) {
        this.startedTime = startedTime;
        return this;
    }
    public String getStartedTime() {
        return this.startedTime;
    }

    public GetFindingRecommendationResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public static class GetFindingRecommendationResponseBodyError extends TeaModel {
        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>InternalError</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>The request processing has failed due to some unknown error.</p>
         */
        @NameInMap("Message")
        public String message;

        public static GetFindingRecommendationResponseBodyError build(java.util.Map<String, ?> map) throws Exception {
            GetFindingRecommendationResponseBodyError self = new GetFindingRecommendationResponseBodyError();
            return TeaModel.build(map, self);
        }

        public GetFindingRecommendationResponseBodyError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetFindingRecommendationResponseBodyError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class GetFindingRecommendationResponseBodyRecommendedStepsOverPrivilegedRecommendedStep extends TeaModel {
        /**
         * <p>The ARN of the currently attached policy.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::system:policy/AliyunOSSFullAccess</p>
         */
        @NameInMap("PolicyArn")
        public String policyArn;

        /**
         * <p>The list of authorization scopes for the current policy.</p>
         */
        @NameInMap("PolicyAttachedScopes")
        public java.util.List<String> policyAttachedScopes;

        /**
         * <p>The time when the policy was last modified. The time is in ISO 8601 format and in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-01-01T00:00:00Z</p>
         */
        @NameInMap("PolicyUpdateTime")
        public String policyUpdateTime;

        /**
         * <p>The recommended action. Valid values: DETACH_POLICY, ATTACH_POLICY.</p>
         * 
         * <strong>example:</strong>
         * <p>DETACH_POLICY</p>
         */
        @NameInMap("RecommendedAction")
        public String recommendedAction;

        /**
         * <p>The ARN of the recommended access policy to grant.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890:policy/RecommendedPolicy</p>
         */
        @NameInMap("RecommendedPolicyArn")
        public String recommendedPolicyArn;

        /**
         * <p>The list of authorization scopes for the recommended new policy.</p>
         */
        @NameInMap("RecommendedPolicyAttachedScopes")
        public java.util.List<String> recommendedPolicyAttachedScopes;

        public static GetFindingRecommendationResponseBodyRecommendedStepsOverPrivilegedRecommendedStep build(java.util.Map<String, ?> map) throws Exception {
            GetFindingRecommendationResponseBodyRecommendedStepsOverPrivilegedRecommendedStep self = new GetFindingRecommendationResponseBodyRecommendedStepsOverPrivilegedRecommendedStep();
            return TeaModel.build(map, self);
        }

        public GetFindingRecommendationResponseBodyRecommendedStepsOverPrivilegedRecommendedStep setPolicyArn(String policyArn) {
            this.policyArn = policyArn;
            return this;
        }
        public String getPolicyArn() {
            return this.policyArn;
        }

        public GetFindingRecommendationResponseBodyRecommendedStepsOverPrivilegedRecommendedStep setPolicyAttachedScopes(java.util.List<String> policyAttachedScopes) {
            this.policyAttachedScopes = policyAttachedScopes;
            return this;
        }
        public java.util.List<String> getPolicyAttachedScopes() {
            return this.policyAttachedScopes;
        }

        public GetFindingRecommendationResponseBodyRecommendedStepsOverPrivilegedRecommendedStep setPolicyUpdateTime(String policyUpdateTime) {
            this.policyUpdateTime = policyUpdateTime;
            return this;
        }
        public String getPolicyUpdateTime() {
            return this.policyUpdateTime;
        }

        public GetFindingRecommendationResponseBodyRecommendedStepsOverPrivilegedRecommendedStep setRecommendedAction(String recommendedAction) {
            this.recommendedAction = recommendedAction;
            return this;
        }
        public String getRecommendedAction() {
            return this.recommendedAction;
        }

        public GetFindingRecommendationResponseBodyRecommendedStepsOverPrivilegedRecommendedStep setRecommendedPolicyArn(String recommendedPolicyArn) {
            this.recommendedPolicyArn = recommendedPolicyArn;
            return this;
        }
        public String getRecommendedPolicyArn() {
            return this.recommendedPolicyArn;
        }

        public GetFindingRecommendationResponseBodyRecommendedStepsOverPrivilegedRecommendedStep setRecommendedPolicyAttachedScopes(java.util.List<String> recommendedPolicyAttachedScopes) {
            this.recommendedPolicyAttachedScopes = recommendedPolicyAttachedScopes;
            return this;
        }
        public java.util.List<String> getRecommendedPolicyAttachedScopes() {
            return this.recommendedPolicyAttachedScopes;
        }

    }

    public static class GetFindingRecommendationResponseBodyRecommendedSteps extends TeaModel {
        /**
         * <p>The details of the recommended step for over-privileged access.</p>
         */
        @NameInMap("OverPrivilegedRecommendedStep")
        public GetFindingRecommendationResponseBodyRecommendedStepsOverPrivilegedRecommendedStep overPrivilegedRecommendedStep;

        public static GetFindingRecommendationResponseBodyRecommendedSteps build(java.util.Map<String, ?> map) throws Exception {
            GetFindingRecommendationResponseBodyRecommendedSteps self = new GetFindingRecommendationResponseBodyRecommendedSteps();
            return TeaModel.build(map, self);
        }

        public GetFindingRecommendationResponseBodyRecommendedSteps setOverPrivilegedRecommendedStep(GetFindingRecommendationResponseBodyRecommendedStepsOverPrivilegedRecommendedStep overPrivilegedRecommendedStep) {
            this.overPrivilegedRecommendedStep = overPrivilegedRecommendedStep;
            return this;
        }
        public GetFindingRecommendationResponseBodyRecommendedStepsOverPrivilegedRecommendedStep getOverPrivilegedRecommendedStep() {
            return this.overPrivilegedRecommendedStep;
        }

    }

}
