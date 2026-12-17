// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class SubmitIProductionJobRequest extends TeaModel {
    /**
     * <p>The name of the algorithm. For the regions supported by each algorithm, see <a href="https://help.aliyun.com/document_detail/43248.html">Regions</a>. Valid values:</p>
     * <ul>
     * <li><p><strong>VideoH2V</strong>: intelligent landscape-to-portrait for video</p>
     * </li>
     * <li><p><strong>VideoDelogo</strong>: video logo removal</p>
     * </li>
     * <li><p><strong>Cover</strong>: intelligent cover</p>
     * </li>
     * <li><p><strong>VideoClip</strong>: video synopsis</p>
     * </li>
     * <li><p><strong>ImageH2V</strong>: intelligent landscape-to-portrait for image</p>
     * </li>
     * <li><p><strong>ImageDelogo</strong>: image logo removal</p>
     * </li>
     * <li><p><strong>CaptionExtraction</strong>: caption extraction (the algorithm takes the URL of the video to be processed as input and outputs the extracted caption file)</p>
     * </li>
     * <li><p><strong>VideoDetext</strong>: video caption removal</p>
     * </li>
     * <li><p><strong>VideoGreenScreenMatting</strong>: image matting (the algorithm takes the URL of the video to be matted and the URL of the replacement background image as input, and outputs the composited video)</p>
     * </li>
     * <li><p><strong>MusicSegmentDetect</strong>: chorus detection (takes the URL of the audio or video to be processed as input, and outputs the start and end times of each detected chorus segment. If no chorus is detected, an empty result is returned)</p>
     * </li>
     * <li><p><strong>AudioMixing</strong>: audio mixing</p>
     * </li>
     * <li><p><strong>AudioBeatDetection</strong>: beat detection (takes the URL of the audio or video to be processed as input, and outputs the detected beat time list BeatList and downbeat time list DownBeatList)</p>
     * </li>
     * <li><p><strong>ImageCartoonize</strong>: 3D style and face stylization (to use the face stylization feature, contact the DingTalk account yuanzhigao1209)</p>
     * </li>
     * <li><p><strong>AudioQualityAssessment</strong>: audio quality assessment</p>
     * </li>
     * <li><p><strong>FaceBeauty</strong>: video face beautification</p>
     * </li>
     * <li><p><strong>SpeechDenoise</strong>: intelligent noise reduction</p>
     * <blockquote>
     * <p>Audio quality assessment supports 16-bit quantized WAV audio files, mono or stereo channels, and sampling rates ranging from 8000 to 48000 Hz.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ImageCartoonize</p>
     */
    @NameInMap("FunctionName")
    public String functionName;

    /**
     * <p>The OSS Bucket of the input file. Currently, only OSS paths are supported, and the region of the OSS bucket must be the same as the region of the current MPS service. You can obtain the path from the <strong>MPS console</strong> &gt; <strong>Media Management</strong> &gt; <strong>Media Library</strong> or by selecting the corresponding bucket in the OSS console.</p>
     * <blockquote>
     * <p>Depending on the algorithm, Input may be required in certain scenarios. Specify this parameter based on your business requirements.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>oss://example-****.oss-cn-shanghai.aliyuncs.com/example.mp4</p>
     */
    @NameInMap("Input")
    public String input;

    /**
     * <p>The algorithm job parameters. This is a JSON object, and the content varies depending on the algorithm. For more information, see <a href="https://help.aliyun.com/document_detail/352026.html">Supplementary description of intelligent production operation parameters</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Model&quot;:&quot;gif&quot;}</p>
     */
    @NameInMap("JobParams")
    public String jobParams;

    /**
     * <p>The algorithm model ID. If this parameter is left empty, the default model for the corresponding algorithm is used. In most cases, leave this parameter empty to use the default model.</p>
     * 
     * <strong>example:</strong>
     * <p>null</p>
     */
    @NameInMap("ModelId")
    public String modelId;

    /**
     * <p>The callback URL. Currently, only MNS MSMQ are supported. You can view the MSMQ path in the <strong>MNS console</strong> &gt; <strong>Queue List</strong> &gt; <strong>Details</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>mns://125340688170****.mns.cn-beijing.aliyuncs.com/queues/example-pipeline</p>
     */
    @NameInMap("NotifyUrl")
    public String notifyUrl;

    /**
     * <p>The OSS Bucket of the output file. Currently, only OSS paths are supported. You can obtain the path from the <strong>MPS console</strong> &gt; <strong>Media Management</strong> &gt; <strong>Media Library</strong> or by selecting the corresponding bucket in the OSS console. The region of the OSS bucket must be the same as the region of the current MPS service.</p>
     * <blockquote>
     * <p>The format is <code>oss://example-****.oss-cn-shanghai.aliyuncs.com/iproduction/{source}-{timestamp}-{sequenceId}.srt</code>, where <code>{source}</code>, <code>{timestamp}</code>, and <code>{sequenceId}</code> are placeholders that are populated with the input file name, UNIX timestamp, and sequence number, respectively. The placeholders are not mandatory. However, for algorithms that produce multiple outputs, such as intelligent cover, include the sequence number placeholder to ensure unique output file paths. The file extension is user-defined.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>oss://example-****.oss-cn-shanghai.aliyuncs.com/iproduction/{source}-{timestamp}-{sequenceId}.srt</p>
     */
    @NameInMap("Output")
    public String output;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The ID of the MPS queue. You can obtain the ID from the <strong>MPS console</strong> &gt; <strong>Global Settings</strong> &gt; <strong>MPS Queue</strong>. This parameter is used to determine the job callback queue and provide tenant isolation. If this parameter is not specified, the default MPS queue is used, which supports a maximum of 10 concurrent jobs and is not bound to message notifications.</p>
     * 
     * <strong>example:</strong>
     * <p>39f8e0bc005e4f309379701645f4****</p>
     */
    @NameInMap("PipelineId")
    public String pipelineId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The job scheduling parameters for configuring task scheduling. This parameter is optional. Leave it empty if not needed.</p>
     * 
     * <strong>example:</strong>
     * <p>null</p>
     */
    @NameInMap("ScheduleParams")
    public String scheduleParams;

    /**
     * <p>The custom business data that is returned in the callback message to the callback URL. This parameter is optional. Leave it empty if not needed.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;key&quot;:&quot;value&quot;}</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static SubmitIProductionJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitIProductionJobRequest self = new SubmitIProductionJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitIProductionJobRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }
    public String getFunctionName() {
        return this.functionName;
    }

    public SubmitIProductionJobRequest setInput(String input) {
        this.input = input;
        return this;
    }
    public String getInput() {
        return this.input;
    }

    public SubmitIProductionJobRequest setJobParams(String jobParams) {
        this.jobParams = jobParams;
        return this;
    }
    public String getJobParams() {
        return this.jobParams;
    }

    public SubmitIProductionJobRequest setModelId(String modelId) {
        this.modelId = modelId;
        return this;
    }
    public String getModelId() {
        return this.modelId;
    }

    public SubmitIProductionJobRequest setNotifyUrl(String notifyUrl) {
        this.notifyUrl = notifyUrl;
        return this;
    }
    public String getNotifyUrl() {
        return this.notifyUrl;
    }

    public SubmitIProductionJobRequest setOutput(String output) {
        this.output = output;
        return this;
    }
    public String getOutput() {
        return this.output;
    }

    public SubmitIProductionJobRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public SubmitIProductionJobRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public SubmitIProductionJobRequest setPipelineId(String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }
    public String getPipelineId() {
        return this.pipelineId;
    }

    public SubmitIProductionJobRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public SubmitIProductionJobRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public SubmitIProductionJobRequest setScheduleParams(String scheduleParams) {
        this.scheduleParams = scheduleParams;
        return this;
    }
    public String getScheduleParams() {
        return this.scheduleParams;
    }

    public SubmitIProductionJobRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
