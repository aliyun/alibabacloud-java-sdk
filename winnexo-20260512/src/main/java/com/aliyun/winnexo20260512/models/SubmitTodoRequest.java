// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class SubmitTodoRequest extends TeaModel {
    /**
     * <p>The answer array. The original text of the question must align with the to-do task question.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("answers")
    public java.util.List<SubmitTodoRequestAnswers> answers;

    /**
     * <p>The platform application token issued by the console. If specified, the operation is performed as the user specified by opsUserId or opsUserCode.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The proxy user code, which is unique within the tenant. This parameter is used only when the application credential is configured as source_uid.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The proxy user ID, which is the WINNEXO platform user ID. This parameter is used only when the application credential is configured as winnexo_uid.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The to-do task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    /**
     * <p>The answer array. The original text of the question must align with the to-do task question.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>todo_abc123</p>
     */
    @NameInMap("todoId")
    public String todoId;

    public static SubmitTodoRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitTodoRequest self = new SubmitTodoRequest();
        return TeaModel.build(map, self);
    }

    public SubmitTodoRequest setAnswers(java.util.List<SubmitTodoRequestAnswers> answers) {
        this.answers = answers;
        return this;
    }
    public java.util.List<SubmitTodoRequestAnswers> getAnswers() {
        return this.answers;
    }

    public SubmitTodoRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public SubmitTodoRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public SubmitTodoRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public SubmitTodoRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public SubmitTodoRequest setTodoId(String todoId) {
        this.todoId = todoId;
        return this;
    }
    public String getTodoId() {
        return this.todoId;
    }

    public static class SubmitTodoRequestAnswers extends TeaModel {
        /**
         * <p>The array of answer values.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("answer")
        public java.util.List<String> answer;

        /**
         * <p>The original text corresponding to questions[].question.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Whether to approve</p>
         */
        @NameInMap("question")
        public String question;

        public static SubmitTodoRequestAnswers build(java.util.Map<String, ?> map) throws Exception {
            SubmitTodoRequestAnswers self = new SubmitTodoRequestAnswers();
            return TeaModel.build(map, self);
        }

        public SubmitTodoRequestAnswers setAnswer(java.util.List<String> answer) {
            this.answer = answer;
            return this;
        }
        public java.util.List<String> getAnswer() {
            return this.answer;
        }

        public SubmitTodoRequestAnswers setQuestion(String question) {
            this.question = question;
            return this;
        }
        public String getQuestion() {
            return this.question;
        }

    }

}
