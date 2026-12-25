// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class AiTryOnResponseBody extends TeaModel {
    /**
     * <p>The error code. This parameter is not returned if the call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned result struct.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;Data&quot;: {
     *     &quot;ImageUrl&quot;: &quot;<a href="https://dashscope-a717.oss-accelerate.aliyuncs.com/1d/7a/20261109/2f0f/06ca433e-c997-9332-bfe1-2153b49dbca6_qwen_image3_serving_output_0.png?Expires=17942978&OSSAccessKeyId=LTAI5tPxpi****jmWrFXrym1&Signature=J2iuXQNt5dA0PR***%2FSTJyo3fEK58%3D">https://dashscope-a717.oss-accelerate.aliyuncs.com/1d/7a/20261109/2f0f/06ca433e-c997-9332-bfe1-2153b49dbca6_qwen_image3_serving_output_0.png?Expires=17942978&amp;OSSAccessKeyId=LTAI5tPxpi****jmWrFXrym1&amp;Signature=J2iuXQNt5dA0PR***%2FSTJyo3fEK58%3D</a>&quot;,
     *     &quot;UsageMap&quot;: {
     *       &quot;ProcessedImageCount&quot;: 1,
     *       &quot;Resolution&quot;: &quot;1K&quot;
     *     },
     *     &quot;ImageHeight&quot;: &quot;1536&quot;,
     *     &quot;ImageWidth&quot;: &quot;1024&quot;
     *   },</p>
     */
    @NameInMap("Data")
    public AiTryOnResponseBodyData data;

    /**
     * <p>The status message. If the call is successful, success is returned. If the call fails, the error message is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID, which is used to identify a unique request.</p>
     * 
     * <strong>example:</strong>
     * <p>E1AD60F1-BAC7-546B-9533-E7AD02B16E3F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful. A value of true indicates success, and a value of false indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static AiTryOnResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AiTryOnResponseBody self = new AiTryOnResponseBody();
        return TeaModel.build(map, self);
    }

    public AiTryOnResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public AiTryOnResponseBody setData(AiTryOnResponseBodyData data) {
        this.data = data;
        return this;
    }
    public AiTryOnResponseBodyData getData() {
        return this.data;
    }

    public AiTryOnResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public AiTryOnResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AiTryOnResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class AiTryOnResponseBodyDataUsageMap extends TeaModel {
        /**
         * <p>The number of processed images.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ProcessedImageCount")
        public Long processedImageCount;

        /**
         * <p>The resolution of the processed image.</p>
         * 
         * <strong>example:</strong>
         * <p>1K</p>
         */
        @NameInMap("Resolution")
        public String resolution;

        public static AiTryOnResponseBodyDataUsageMap build(java.util.Map<String, ?> map) throws Exception {
            AiTryOnResponseBodyDataUsageMap self = new AiTryOnResponseBodyDataUsageMap();
            return TeaModel.build(map, self);
        }

        public AiTryOnResponseBodyDataUsageMap setProcessedImageCount(Long processedImageCount) {
            this.processedImageCount = processedImageCount;
            return this;
        }
        public Long getProcessedImageCount() {
            return this.processedImageCount;
        }

        public AiTryOnResponseBodyDataUsageMap setResolution(String resolution) {
            this.resolution = resolution;
            return this;
        }
        public String getResolution() {
            return this.resolution;
        }

    }

    public static class AiTryOnResponseBodyData extends TeaModel {
        /**
         * <p>The actual height of the generated image in pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>1360</p>
         */
        @NameInMap("ImageHeight")
        public String imageHeight;

        /**
         * <p>The URL of the generated result image.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/virtual-try-on-result.png">https://example.com/virtual-try-on-result.png</a></p>
         */
        @NameInMap("ImageUrl")
        public String imageUrl;

        /**
         * <p>The actual width of the generated image in pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>768</p>
         */
        @NameInMap("ImageWidth")
        public String imageWidth;

        /**
         * <p>The usage field.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ProcessedImageCount&quot;:1,&quot;Resolution&quot;:&quot;1K&quot;}</p>
         */
        @NameInMap("UsageMap")
        public AiTryOnResponseBodyDataUsageMap usageMap;

        public static AiTryOnResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            AiTryOnResponseBodyData self = new AiTryOnResponseBodyData();
            return TeaModel.build(map, self);
        }

        public AiTryOnResponseBodyData setImageHeight(String imageHeight) {
            this.imageHeight = imageHeight;
            return this;
        }
        public String getImageHeight() {
            return this.imageHeight;
        }

        public AiTryOnResponseBodyData setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }
        public String getImageUrl() {
            return this.imageUrl;
        }

        public AiTryOnResponseBodyData setImageWidth(String imageWidth) {
            this.imageWidth = imageWidth;
            return this;
        }
        public String getImageWidth() {
            return this.imageWidth;
        }

        public AiTryOnResponseBodyData setUsageMap(AiTryOnResponseBodyDataUsageMap usageMap) {
            this.usageMap = usageMap;
            return this;
        }
        public AiTryOnResponseBodyDataUsageMap getUsageMap() {
            return this.usageMap;
        }

    }

}
