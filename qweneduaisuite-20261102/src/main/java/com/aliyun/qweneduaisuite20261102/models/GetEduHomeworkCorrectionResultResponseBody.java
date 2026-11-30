// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qweneduaisuite20261102.models;

import com.aliyun.tea.*;

public class GetEduHomeworkCorrectionResultResponseBody extends TeaModel {
    /**
     * <p>The result code. A value of SUCCESS indicates normal processing. A specific error code indicates a failure.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business data. This field is usually empty when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;requestId&quot;: &quot;3f1c9a52-1e2b-4c77-9a30-8f2e1d4b0a11&quot;,
     *   &quot;code&quot;: &quot;SUCCESS&quot;,
     *   &quot;message&quot;: &quot;success&quot;,
     *   &quot;data&quot;: {
     *     &quot;taskId&quot;: &quot;5a77ddee890c4f3abfe95319628d45f6&quot;,
     *     &quot;status&quot;: &quot;running&quot;,
     *     &quot;dewarpUrl&quot;: &quot;<a href="https://cdn.example.com/dewarp/0aa71449.jpg?Expires=1789999999&Signature=">https://cdn.example.com/dewarp/0aa71449.jpg?Expires=1789999999&amp;Signature=</a>...&quot;,
     *     &quot;angle&quot;: 0,
     *     &quot;questionResults&quot;: [
     *       {
     *         &quot;questionId&quot;: &quot;bf880a1500573dc39d7ad16900e6008b&quot;,
     *         &quot;questionType&quot;: &quot;Fill-in-the-blank question&quot;,
     *         &quot;questionContent&quot;: &quot;Calculate and fill in the blanks: 350+1=( ), 2800+30=( ).&quot;,
     *         &quot;finish&quot;: true,
     *         &quot;questionPoints&quot;: [
     *           [
     *             { &quot;x&quot;: 65, &quot;y&quot;: 303 },
     *             { &quot;x&quot;: 464, &quot;y&quot;: 304 },
     *             { &quot;x&quot;: 464, &quot;y&quot;: 440 },
     *             { &quot;x&quot;: 64, &quot;y&quot;: 440 }
     *           ]
     *         ],
     *         &quot;answerResults&quot;: [
     *           {
     *             &quot;answerPoints&quot;: [
     *               { &quot;x&quot;: 300, &quot;y&quot;: 330 },
     *               { &quot;x&quot;: 450, &quot;y&quot;: 330 },
     *               { &quot;x&quot;: 450, &quot;y&quot;: 400 },
     *               { &quot;x&quot;: 300, &quot;y&quot;: 400 }
     *             ],
     *             &quot;userAnswer&quot;: &quot;351&quot;,
     *             &quot;standardAnswer&quot;: &quot;351&quot;,
     *             &quot;checkResult&quot;: &quot;true&quot;,
     *             &quot;checkPoint&quot;: { &quot;x&quot;: 425, &quot;y&quot;: 350 }
     *           },
     *           {
     *             &quot;answerPoints&quot;: [
     *               { &quot;x&quot;: 300, &quot;y&quot;: 330 },
     *               { &quot;x&quot;: 450, &quot;y&quot;: 330 },
     *               { &quot;x&quot;: 450, &quot;y&quot;: 400 },
     *               { &quot;x&quot;: 300, &quot;y&quot;: 400 }
     *             ],
     *             &quot;userAnswer&quot;: &quot;283&quot;,
     *             &quot;standardAnswer&quot;: &quot;2830&quot;,
     *             &quot;checkResult&quot;: &quot;false&quot;,
     *             &quot;checkPoint&quot;: { &quot;x&quot;: 425, &quot;y&quot;: 390 }
     *           }
     *         ],
     *         &quot;solution&quot;: &quot;350+1=351; 2800+30=2830.&quot;
     *       },
     *       {
     *         &quot;questionId&quot;: &quot;9f1cad5bc12b34a69eec437060235b35&quot;,
     *         &quot;finish&quot;: false,
     *         &quot;questionPoints&quot;: [
     *           [
     *             { &quot;x&quot;: 66, &quot;y&quot;: 740 },
     *             { &quot;x&quot;: 465, &quot;y&quot;: 741 },
     *             { &quot;x&quot;: 465, &quot;y&quot;: 870 },
     *             { &quot;x&quot;: 65, &quot;y&quot;: 870 }
     *           ]
     *         ]
     *       }
     *     ]
     *   }
     * }</p>
     */
    @NameInMap("data")
    public GetEduHomeworkCorrectionResultResponseBodyData data;

    /**
     * <p>The error message. A value of success indicates a successful request. An error description indicates a failed request.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID, which can be used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>3f1c9a52-1e2b-4c77-9a30-8f2e1d4b0a11</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetEduHomeworkCorrectionResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetEduHomeworkCorrectionResultResponseBody self = new GetEduHomeworkCorrectionResultResponseBody();
        return TeaModel.build(map, self);
    }

    public GetEduHomeworkCorrectionResultResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetEduHomeworkCorrectionResultResponseBody setData(GetEduHomeworkCorrectionResultResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetEduHomeworkCorrectionResultResponseBodyData getData() {
        return this.data;
    }

    public GetEduHomeworkCorrectionResultResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetEduHomeworkCorrectionResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsAnswerPoints extends TeaModel {
        /**
         * <p>The X-axis coordinate value.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("x")
        public Long x;

        /**
         * <p>The Y-axis coordinate value.</p>
         * 
         * <strong>example:</strong>
         * <p>980</p>
         */
        @NameInMap("y")
        public Long y;

        public static GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsAnswerPoints build(java.util.Map<String, ?> map) throws Exception {
            GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsAnswerPoints self = new GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsAnswerPoints();
            return TeaModel.build(map, self);
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsAnswerPoints setX(Long x) {
            this.x = x;
            return this;
        }
        public Long getX() {
            return this.x;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsAnswerPoints setY(Long y) {
            this.y = y;
            return this;
        }
        public Long getY() {
            return this.y;
        }

    }

    public static class GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsCheckPoint extends TeaModel {
        /**
         * <p>The X-axis coordinate value.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("x")
        public Long x;

        /**
         * <p>The Y-axis coordinate value.</p>
         * 
         * <strong>example:</strong>
         * <p>980</p>
         */
        @NameInMap("y")
        public Long y;

        public static GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsCheckPoint build(java.util.Map<String, ?> map) throws Exception {
            GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsCheckPoint self = new GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsCheckPoint();
            return TeaModel.build(map, self);
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsCheckPoint setX(Long x) {
            this.x = x;
            return this;
        }
        public Long getX() {
            return this.x;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsCheckPoint setY(Long y) {
            this.y = y;
            return this;
        }
        public Long getY() {
            return this.y;
        }

    }

    public static class GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResults extends TeaModel {
        /**
         * <p>The coordinate group of the user answer area. It generally contains four vertex coordinates, arranged in the order of top-left, top-right, bottom-right, and bottom-left.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;x&quot;:411,&quot;y&quot;:257},{&quot;x&quot;:572,&quot;y&quot;:257},{&quot;x&quot;:572,&quot;y&quot;:293},{&quot;x&quot;:411,&quot;y&quot;:293}]</p>
         */
        @NameInMap("answerPoints")
        public java.util.List<GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsAnswerPoints> answerPoints;

        /**
         * <p>The coordinates of the grading mark point.</p>
         * 
         * <strong>example:</strong>
         * <p>{ &quot;x&quot;: 316, &quot;y&quot;: 267 }</p>
         */
        @NameInMap("checkPoint")
        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsCheckPoint checkPoint;

        /**
         * <p>The grading result. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Correct.</li>
         * <li><strong>false</strong>: Incorrect.</li>
         * <li><strong>unknown</strong>: Unable to determine.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("checkResult")
        public String checkResult;

        /**
         * <p>The ground truth.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("standardAnswer")
        public String standardAnswer;

        /**
         * <p>The student answer.</p>
         * 
         * <strong>example:</strong>
         * <p>980</p>
         */
        @NameInMap("userAnswer")
        public String userAnswer;

        public static GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResults build(java.util.Map<String, ?> map) throws Exception {
            GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResults self = new GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResults();
            return TeaModel.build(map, self);
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResults setAnswerPoints(java.util.List<GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsAnswerPoints> answerPoints) {
            this.answerPoints = answerPoints;
            return this;
        }
        public java.util.List<GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsAnswerPoints> getAnswerPoints() {
            return this.answerPoints;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResults setCheckPoint(GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsCheckPoint checkPoint) {
            this.checkPoint = checkPoint;
            return this;
        }
        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResultsCheckPoint getCheckPoint() {
            return this.checkPoint;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResults setCheckResult(String checkResult) {
            this.checkResult = checkResult;
            return this;
        }
        public String getCheckResult() {
            return this.checkResult;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResults setStandardAnswer(String standardAnswer) {
            this.standardAnswer = standardAnswer;
            return this;
        }
        public String getStandardAnswer() {
            return this.standardAnswer;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResults setUserAnswer(String userAnswer) {
            this.userAnswer = userAnswer;
            return this;
        }
        public String getUserAnswer() {
            return this.userAnswer;
        }

    }

    public static class GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsQuestionPoints extends TeaModel {
        /**
         * <p>The X-axis coordinate value.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("x")
        public Long x;

        /**
         * <p>The Y-axis coordinate value.</p>
         * 
         * <strong>example:</strong>
         * <p>980</p>
         */
        @NameInMap("y")
        public Long y;

        public static GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsQuestionPoints build(java.util.Map<String, ?> map) throws Exception {
            GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsQuestionPoints self = new GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsQuestionPoints();
            return TeaModel.build(map, self);
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsQuestionPoints setX(Long x) {
            this.x = x;
            return this;
        }
        public Long getX() {
            return this.x;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsQuestionPoints setY(Long y) {
            this.y = y;
            return this;
        }
        public Long getY() {
            return this.y;
        }

    }

    public static class GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults extends TeaModel {
        /**
         * <p>The answer points and grading results.</p>
         */
        @NameInMap("answerResults")
        public java.util.List<GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResults> answerResults;

        /**
         * <p>Specifies whether the task is completed. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The task is completed.</li>
         * <li><strong>false</strong>: The task is not completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("finish")
        public Boolean finish;

        /**
         * <p>The question content text, which can include LaTeX, line breaks, and whitespace.</p>
         * 
         * <strong>example:</strong>
         * <p>Calculate and fill in the blanks: 350+1=( ), 2800+30=( )</p>
         */
        @NameInMap("questionContent")
        public String questionContent;

        /**
         * <p>The question ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9f1cad5bc12b34a69eec437060235b35</p>
         */
        @NameInMap("questionId")
        public String questionId;

        /**
         * <p>The coordinate group of the question area. It generally contains four vertex coordinates, arranged in the order of top-left, top-right, bottom-right, and bottom-left.</p>
         * 
         * <strong>example:</strong>
         * <p>[[{&quot;x&quot;:65,&quot;y&quot;:303},{&quot;x&quot;:464,&quot;y&quot;:304},{&quot;x&quot;:464,&quot;y&quot;:440},{&quot;x&quot;:64,&quot;y&quot;:440}]]</p>
         */
        @NameInMap("questionPoints")
        public java.util.List<java.util.List<GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsQuestionPoints>> questionPoints;

        /**
         * <p>The question type.</p>
         * 
         * <strong>example:</strong>
         * <p>Multiple-choice question</p>
         */
        @NameInMap("questionType")
        public String questionType;

        /**
         * <p>The question analysis and solution.</p>
         * 
         * <strong>example:</strong>
         * <p>Question analysis and solution</p>
         */
        @NameInMap("solution")
        public String solution;

        public static GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults build(java.util.Map<String, ?> map) throws Exception {
            GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults self = new GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults();
            return TeaModel.build(map, self);
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults setAnswerResults(java.util.List<GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResults> answerResults) {
            this.answerResults = answerResults;
            return this;
        }
        public java.util.List<GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsAnswerResults> getAnswerResults() {
            return this.answerResults;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults setFinish(Boolean finish) {
            this.finish = finish;
            return this;
        }
        public Boolean getFinish() {
            return this.finish;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults setQuestionContent(String questionContent) {
            this.questionContent = questionContent;
            return this;
        }
        public String getQuestionContent() {
            return this.questionContent;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults setQuestionId(String questionId) {
            this.questionId = questionId;
            return this;
        }
        public String getQuestionId() {
            return this.questionId;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults setQuestionPoints(java.util.List<java.util.List<GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsQuestionPoints>> questionPoints) {
            this.questionPoints = questionPoints;
            return this;
        }
        public java.util.List<java.util.List<GetEduHomeworkCorrectionResultResponseBodyDataQuestionResultsQuestionPoints>> getQuestionPoints() {
            return this.questionPoints;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults setQuestionType(String questionType) {
            this.questionType = questionType;
            return this;
        }
        public String getQuestionType() {
            return this.questionType;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults setSolution(String solution) {
            this.solution = solution;
            return this;
        }
        public String getSolution() {
            return this.solution;
        }

    }

    public static class GetEduHomeworkCorrectionResultResponseBodyDataUsage extends TeaModel {
        /**
         * <p>The number of output tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("completionTokens")
        public Integer completionTokens;

        /**
         * <p>The number of input tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("promptTokens")
        public Integer promptTokens;

        public static GetEduHomeworkCorrectionResultResponseBodyDataUsage build(java.util.Map<String, ?> map) throws Exception {
            GetEduHomeworkCorrectionResultResponseBodyDataUsage self = new GetEduHomeworkCorrectionResultResponseBodyDataUsage();
            return TeaModel.build(map, self);
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataUsage setCompletionTokens(Integer completionTokens) {
            this.completionTokens = completionTokens;
            return this;
        }
        public Integer getCompletionTokens() {
            return this.completionTokens;
        }

        public GetEduHomeworkCorrectionResultResponseBodyDataUsage setPromptTokens(Integer promptTokens) {
            this.promptTokens = promptTokens;
            return this;
        }
        public Integer getPromptTokens() {
            return this.promptTokens;
        }

    }

    public static class GetEduHomeworkCorrectionResultResponseBodyData extends TeaModel {
        /**
         * <p>The image rotation angle in the clockwise direction, in degrees.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("angle")
        public Long angle;

        /**
         * <p>The URL of the corrected image, which serves as the baseline for all result coordinates. If dewarp is set to false, this may be the rotated original image.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/dewarp.jpg">https://example.com/dewarp.jpg</a></p>
         */
        @NameInMap("dewarpUrl")
        public String dewarpUrl;

        /**
         * <p>The question recognition and grading results.</p>
         */
        @NameInMap("questionResults")
        public java.util.List<GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults> questionResults;

        /**
         * <p>The task status. Valid values:</p>
         * <ul>
         * <li><strong>running</strong>: The task is running.</li>
         * <li><strong>success</strong>: The task is successful.</li>
         * <li><strong>failed</strong>: The task failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>running / success / failed</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The unique identifier of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>task-20261116-abc123</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The token usage, returned after the task is completed.</p>
         */
        @NameInMap("usage")
        public GetEduHomeworkCorrectionResultResponseBodyDataUsage usage;

        public static GetEduHomeworkCorrectionResultResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetEduHomeworkCorrectionResultResponseBodyData self = new GetEduHomeworkCorrectionResultResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetEduHomeworkCorrectionResultResponseBodyData setAngle(Long angle) {
            this.angle = angle;
            return this;
        }
        public Long getAngle() {
            return this.angle;
        }

        public GetEduHomeworkCorrectionResultResponseBodyData setDewarpUrl(String dewarpUrl) {
            this.dewarpUrl = dewarpUrl;
            return this;
        }
        public String getDewarpUrl() {
            return this.dewarpUrl;
        }

        public GetEduHomeworkCorrectionResultResponseBodyData setQuestionResults(java.util.List<GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults> questionResults) {
            this.questionResults = questionResults;
            return this;
        }
        public java.util.List<GetEduHomeworkCorrectionResultResponseBodyDataQuestionResults> getQuestionResults() {
            return this.questionResults;
        }

        public GetEduHomeworkCorrectionResultResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetEduHomeworkCorrectionResultResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public GetEduHomeworkCorrectionResultResponseBodyData setUsage(GetEduHomeworkCorrectionResultResponseBodyDataUsage usage) {
            this.usage = usage;
            return this;
        }
        public GetEduHomeworkCorrectionResultResponseBodyDataUsage getUsage() {
            return this.usage;
        }

    }

}
