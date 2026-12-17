// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class QueryIProductionJobResponseBody extends TeaModel {
    /**
     * <p>The algorithm name. Valid values:</p>
     * <ul>
     * <li><p><strong>VideoH2V</strong>: intelligent landscape-to-portrait.</p>
     * </li>
     * <li><p><strong>VideoDelogo</strong>: video logo removal.</p>
     * </li>
     * <li><p><strong>Cover</strong>: intelligent cover.</p>
     * </li>
     * <li><p><strong>VideoClip</strong>: video synopsis.</p>
     * </li>
     * <li><p><strong>ImageH2V</strong>: landscape-to-portrait.</p>
     * </li>
     * <li><p><strong>ImageDelogo</strong>: image logo removal.</p>
     * </li>
     * <li><p><strong>CaptionExtraction</strong>: caption extraction.</p>
     * </li>
     * <li><p><strong>VideoDetext</strong>: video caption removal.</p>
     * </li>
     * <li><p><strong>VideoGreenScreenMatting</strong>: image matting.</p>
     * </li>
     * <li><p><strong>MusicSegmentDetect</strong>: chorus detection.</p>
     * </li>
     * <li><p><strong>AudioMixing</strong>: audio mixing.</p>
     * </li>
     * <li><p><strong>AudioBeatDetection</strong>: beat detection.</p>
     * </li>
     * <li><p><strong>ImageCartoonize</strong>: 3D style and face stylization. To use the face stylization feature, contact the DingTalk account yuanzhigao1209.</p>
     * </li>
     * <li><p><strong>AudioQualityAssessment</strong>: audio quality assessment.</p>
     * <blockquote>
     * <p>Audio quality assessment supports 16-bit quantized WAV audio files with mono or stereo channels and a sampling rate range of 8000 to 48000 Hz.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ImageCartoonize</p>
     */
    @NameInMap("FunctionName")
    public String functionName;

    /**
     * <p>The OSS bucket of the input file.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://example-****.oss-cn-hangzhou.aliyuncs.com/example.mp4</p>
     */
    @NameInMap("Input")
    public String input;

    /**
     * <p>The job ID.</p>
     * 
     * <strong>example:</strong>
     * <p>88c6ca184c0e432bbf5b665e2a15****</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The algorithm job parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>{mode:&quot;gif&quot;}</p>
     */
    @NameInMap("JobParams")
    public String jobParams;

    /**
     * <p>The OSS bucket of the output file.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://example-****.oss-cn-hangzhou.aliyuncs.com/iproduction/{source}-{timestamp}-{sequenceId}.srt</p>
     */
    @NameInMap("Output")
    public String output;

    /**
     * <p>The MPS queue ID.</p>
     * 
     * <strong>example:</strong>
     * <p>39f8e0bc005e4f309379701645f4****</p>
     */
    @NameInMap("PipelineId")
    public String pipelineId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>D127C68E-F1A1-4CE5-A874-8FF724881A12</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The detailed information about the job result. For more information, see <a href="https://help.aliyun.com/document_detail/352026.html">Supplementary description of intelligent production operation parameters</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Code&quot;:&quot;Success&quot;,&quot;Data&quot;:&quot;{&quot;result&quot;:[{&quot;file&quot;:&quot;iproduction/test-result.jpg&quot;},{&quot;file&quot;:&quot;iproduction/test-origin.jpg&quot;}]}&quot;,&quot;Message&quot;:&quot;Successful.&quot;}</p>
     */
    @NameInMap("Result")
    public String result;

    /**
     * <p>The job status. Valid values:</p>
     * <ul>
     * <li><p>Queuing: The job is queued.</p>
     * </li>
     * <li><p>Analysing: The job is being analyzed.</p>
     * </li>
     * <li><p>Fail: The job failed.</p>
     * </li>
     * <li><p>Success: The job succeeded.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("State")
    public String state;

    /**
     * <p>The user business data.</p>
     * 
     * <strong>example:</strong>
     * <p>null</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static QueryIProductionJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryIProductionJobResponseBody self = new QueryIProductionJobResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryIProductionJobResponseBody setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }
    public String getFunctionName() {
        return this.functionName;
    }

    public QueryIProductionJobResponseBody setInput(String input) {
        this.input = input;
        return this;
    }
    public String getInput() {
        return this.input;
    }

    public QueryIProductionJobResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public QueryIProductionJobResponseBody setJobParams(String jobParams) {
        this.jobParams = jobParams;
        return this;
    }
    public String getJobParams() {
        return this.jobParams;
    }

    public QueryIProductionJobResponseBody setOutput(String output) {
        this.output = output;
        return this;
    }
    public String getOutput() {
        return this.output;
    }

    public QueryIProductionJobResponseBody setPipelineId(String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }
    public String getPipelineId() {
        return this.pipelineId;
    }

    public QueryIProductionJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryIProductionJobResponseBody setResult(String result) {
        this.result = result;
        return this;
    }
    public String getResult() {
        return this.result;
    }

    public QueryIProductionJobResponseBody setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public QueryIProductionJobResponseBody setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
