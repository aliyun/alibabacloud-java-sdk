// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class AppLoginFlow extends TeaModel {
    /**
     * <p>The expiration time of the logon flow, in ISO 8601 UTC format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-06T08:50:00Z</p>
     */
    @NameInMap("ExpiresAt")
    public String expiresAt;

    /**
     * <p>The logon flow ID, which is passed back as FlowId in subsequent requests.</p>
     * 
     * <strong>example:</strong>
     * <p>3ef1fb5b-ddcf-4050-b3e2-294cc8fa4538</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The allowed logon methods, with code supported in the initial version.</p>
     */
    @NameInMap("Methods")
    public java.util.List<String> methods;

    /**
     * <p>The steps that can be submitted for the current flow and their validation information. To continue the logon, select a value from <code>Steps</code> as <code>Step</code> and pass <code>Generation</code> as is to <code>ExpectedGeneration</code>. When the flow ends, <code>Steps</code> is empty.</p>
     */
    @NameInMap("Next")
    public AppLoginFlowNext next;

    public static AppLoginFlow build(java.util.Map<String, ?> map) throws Exception {
        AppLoginFlow self = new AppLoginFlow();
        return TeaModel.build(map, self);
    }

    public AppLoginFlow setExpiresAt(String expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }
    public String getExpiresAt() {
        return this.expiresAt;
    }

    public AppLoginFlow setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public AppLoginFlow setMethods(java.util.List<String> methods) {
        this.methods = methods;
        return this;
    }
    public java.util.List<String> getMethods() {
        return this.methods;
    }

    public AppLoginFlow setNext(AppLoginFlowNext next) {
        this.next = next;
        return this;
    }
    public AppLoginFlowNext getNext() {
        return this.next;
    }

    public static class AppLoginFlowNext extends TeaModel {
        /**
         * <p>The expiration time of the verification code, in ISO 8601 UTC format. This is returned only during the challenge stage.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-06T08:45:00Z</p>
         */
        @NameInMap("CodeExpiresAt")
        public String codeExpiresAt;

        /**
         * <p>The current verification code generation, which is initially 0. Pass it as is to ExpectedGeneration when submitting the next step.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Generation")
        public Integer generation;

        /**
         * <p>The remaining seconds until a code can be resent. This is returned when a code-sending step already exists.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("ResendAfterSeconds")
        public Integer resendAfterSeconds;

        /**
         * <p>The submittable steps for the current stage. Resending still requires meeting the cooldown period. An empty array is returned in the terminal state.</p>
         */
        @NameInMap("Steps")
        public java.util.List<String> steps;

        public static AppLoginFlowNext build(java.util.Map<String, ?> map) throws Exception {
            AppLoginFlowNext self = new AppLoginFlowNext();
            return TeaModel.build(map, self);
        }

        public AppLoginFlowNext setCodeExpiresAt(String codeExpiresAt) {
            this.codeExpiresAt = codeExpiresAt;
            return this;
        }
        public String getCodeExpiresAt() {
            return this.codeExpiresAt;
        }

        public AppLoginFlowNext setGeneration(Integer generation) {
            this.generation = generation;
            return this;
        }
        public Integer getGeneration() {
            return this.generation;
        }

        public AppLoginFlowNext setResendAfterSeconds(Integer resendAfterSeconds) {
            this.resendAfterSeconds = resendAfterSeconds;
            return this;
        }
        public Integer getResendAfterSeconds() {
            return this.resendAfterSeconds;
        }

        public AppLoginFlowNext setSteps(java.util.List<String> steps) {
            this.steps = steps;
            return this;
        }
        public java.util.List<String> getSteps() {
            return this.steps;
        }

    }

}
