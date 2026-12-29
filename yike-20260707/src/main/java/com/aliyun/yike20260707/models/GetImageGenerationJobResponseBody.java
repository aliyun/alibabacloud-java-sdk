// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetImageGenerationJobResponseBody extends TeaModel {
    /**
     * <p>The image generation job.</p>
     */
    @NameInMap("ImageGenerationJob")
    public GetImageGenerationJobResponseBodyImageGenerationJob imageGenerationJob;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong>63E8B7C7-4812-46AD-0FA56029AC86</strong></strong></p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetImageGenerationJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetImageGenerationJobResponseBody self = new GetImageGenerationJobResponseBody();
        return TeaModel.build(map, self);
    }

    public GetImageGenerationJobResponseBody setImageGenerationJob(GetImageGenerationJobResponseBodyImageGenerationJob imageGenerationJob) {
        this.imageGenerationJob = imageGenerationJob;
        return this;
    }
    public GetImageGenerationJobResponseBodyImageGenerationJob getImageGenerationJob() {
        return this.imageGenerationJob;
    }

    public GetImageGenerationJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetImageGenerationJobResponseBodyImageGenerationJob extends TeaModel {
        /**
         * <p>The aspect ratio of the video.</p>
         * 
         * <strong>example:</strong>
         * <p>16:9</p>
         */
        @NameInMap("AspectRatio")
        public String aspectRatio;

        /**
         * <p>The error message. The value is a string and is returned when the job status is Failed.</p>
         * 
         * <strong>example:</strong>
         * <p>Input file not found.</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The extended response fields.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ErrorCode&quot;:&quot;InvalidParameter&quot;,&quot;ErrorMessage&quot;:&quot;media[1]: model error &quot;</p>
         */
        @NameInMap("ExtendData")
        public String extendData;

        /**
         * <p>The job input.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Prompt&quot;:&quot;Image 1 is on the basketball court, performing a slam dunk with Image 2&quot;}</p>
         */
        @NameInMap("Input")
        public String input;

        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ag_68ca759b4903b255*******</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The job feature configurations. No configuration is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("JobParameters")
        public String jobParameters;

        /**
         * <p>The job type.</p>
         * 
         * <strong>example:</strong>
         * <p>text_to_image</p>
         */
        @NameInMap("JobType")
        public String jobType;

        /**
         * <p>The model name.</p>
         * 
         * <strong>example:</strong>
         * <p>wan2.7-image</p>
         */
        @NameInMap("Model")
        public String model;

        /**
         * <p>The number of generated images.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("N")
        public String n;

        /**
         * <p>The generation result. The value is a JSON string that contains the following fields:</p>
         * <ul>
         * <li>Medias: the list of media information (Media objects). A Media object contains the following fields:<ul>
         * <li>MediaId: String. The media asset ID.</li>
         * <li>OutputUrl: String. The media URL, including the authentication string.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Medias&quot;:[{&quot;MediaId&quot;:&quot;<em><strong>e3700761971f19c32e7e7d5496</strong></em>&quot;,&quot;OutputUrl&quot;:&quot;https://<strong>bucket</strong>.oss-ap-southeast-1.aliyuncs.com/xxx.prd&quot;}]}</p>
         */
        @NameInMap("Output")
        public String output;

        /**
         * <p>The resolution of the generated video.</p>
         * 
         * <strong>example:</strong>
         * <p>1K</p>
         */
        @NameInMap("Resolution")
        public String resolution;

        /**
         * <p>The scene type. Currently, only <code>general</code> is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>general</p>
         */
        @NameInMap("Scene")
        public String scene;

        /**
         * <p>The job status. Valid values:</p>
         * <ul>
         * <li>Created: The job is created.</li>
         * <li>Queuing: The job is queued.</li>
         * <li>Executing: The job is being executed.</li>
         * <li>Finished: The job succeeded.</li>
         * <li>Failed: The job failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Executing</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The user business information.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("UserData")
        public String userData;

        public static GetImageGenerationJobResponseBodyImageGenerationJob build(java.util.Map<String, ?> map) throws Exception {
            GetImageGenerationJobResponseBodyImageGenerationJob self = new GetImageGenerationJobResponseBodyImageGenerationJob();
            return TeaModel.build(map, self);
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setAspectRatio(String aspectRatio) {
            this.aspectRatio = aspectRatio;
            return this;
        }
        public String getAspectRatio() {
            return this.aspectRatio;
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setExtendData(String extendData) {
            this.extendData = extendData;
            return this;
        }
        public String getExtendData() {
            return this.extendData;
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setInput(String input) {
            this.input = input;
            return this;
        }
        public String getInput() {
            return this.input;
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setJobParameters(String jobParameters) {
            this.jobParameters = jobParameters;
            return this;
        }
        public String getJobParameters() {
            return this.jobParameters;
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setJobType(String jobType) {
            this.jobType = jobType;
            return this;
        }
        public String getJobType() {
            return this.jobType;
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setModel(String model) {
            this.model = model;
            return this;
        }
        public String getModel() {
            return this.model;
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setN(String n) {
            this.n = n;
            return this;
        }
        public String getN() {
            return this.n;
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setOutput(String output) {
            this.output = output;
            return this;
        }
        public String getOutput() {
            return this.output;
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setResolution(String resolution) {
            this.resolution = resolution;
            return this;
        }
        public String getResolution() {
            return this.resolution;
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setScene(String scene) {
            this.scene = scene;
            return this;
        }
        public String getScene() {
            return this.scene;
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetImageGenerationJobResponseBodyImageGenerationJob setUserData(String userData) {
            this.userData = userData;
            return this;
        }
        public String getUserData() {
            return this.userData;
        }

    }

}
