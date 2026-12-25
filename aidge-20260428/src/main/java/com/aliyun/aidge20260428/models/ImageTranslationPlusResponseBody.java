// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class ImageTranslationPlusResponseBody extends TeaModel {
    /**
     * <p>The error code. This parameter is not returned for successful calls.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The submission result of the asynchronous task.</p>
     */
    @NameInMap("Data")
    public ImageTranslationPlusResponseBodyData data;

    /**
     * <p>The error message. This parameter is not returned for successful calls.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>E1AD60F1-BAC7-546B-9533-E7AD02B16E3F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful. Valid values:</p>
     * <ul>
     * <li>true: The call is successful.</li>
     * <li>false: The call fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ImageTranslationPlusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ImageTranslationPlusResponseBody self = new ImageTranslationPlusResponseBody();
        return TeaModel.build(map, self);
    }

    public ImageTranslationPlusResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ImageTranslationPlusResponseBody setData(ImageTranslationPlusResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ImageTranslationPlusResponseBodyData getData() {
        return this.data;
    }

    public ImageTranslationPlusResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ImageTranslationPlusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ImageTranslationPlusResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ImageTranslationPlusResponseBodyDataGenFilesResultList extends TeaModel {
        /**
         * <p>The URL of the translated image.</p>
         * 
         * <strong>example:</strong>
         * <p>Image information</p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        /**
         * <p>The translation language.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        @NameInMap("Language")
        public String language;

        public static ImageTranslationPlusResponseBodyDataGenFilesResultList build(java.util.Map<String, ?> map) throws Exception {
            ImageTranslationPlusResponseBodyDataGenFilesResultList self = new ImageTranslationPlusResponseBodyDataGenFilesResultList();
            return TeaModel.build(map, self);
        }

        public ImageTranslationPlusResponseBodyDataGenFilesResultList setFileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
            return this;
        }
        public String getFileUrl() {
            return this.fileUrl;
        }

        public ImageTranslationPlusResponseBodyDataGenFilesResultList setLanguage(String language) {
            this.language = language;
            return this;
        }
        public String getLanguage() {
            return this.language;
        }

    }

    public static class ImageTranslationPlusResponseBodyDataGenFiles extends TeaModel {
        /**
         * <p>The editor details.</p>
         * 
         * <strong>example:</strong>
         * <p>Layer information</p>
         */
        @NameInMap("EditInfo")
        public String editInfo;

        /**
         * <p>The layer information result.</p>
         */
        @NameInMap("ResultList")
        public java.util.List<ImageTranslationPlusResponseBodyDataGenFilesResultList> resultList;

        /**
         * <p>The URL of the image.</p>
         * 
         * <strong>example:</strong>
         * <p>image</p>
         */
        @NameInMap("SrcImage")
        public String srcImage;

        public static ImageTranslationPlusResponseBodyDataGenFiles build(java.util.Map<String, ?> map) throws Exception {
            ImageTranslationPlusResponseBodyDataGenFiles self = new ImageTranslationPlusResponseBodyDataGenFiles();
            return TeaModel.build(map, self);
        }

        public ImageTranslationPlusResponseBodyDataGenFiles setEditInfo(String editInfo) {
            this.editInfo = editInfo;
            return this;
        }
        public String getEditInfo() {
            return this.editInfo;
        }

        public ImageTranslationPlusResponseBodyDataGenFiles setResultList(java.util.List<ImageTranslationPlusResponseBodyDataGenFilesResultList> resultList) {
            this.resultList = resultList;
            return this;
        }
        public java.util.List<ImageTranslationPlusResponseBodyDataGenFilesResultList> getResultList() {
            return this.resultList;
        }

        public ImageTranslationPlusResponseBodyDataGenFiles setSrcImage(String srcImage) {
            this.srcImage = srcImage;
            return this;
        }
        public String getSrcImage() {
            return this.srcImage;
        }

    }

    public static class ImageTranslationPlusResponseBodyDataResultList extends TeaModel {
        /**
         * <p>The file path.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://img.alicdn.com/example.png">https://img.alicdn.com/example.png</a></p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        public static ImageTranslationPlusResponseBodyDataResultList build(java.util.Map<String, ?> map) throws Exception {
            ImageTranslationPlusResponseBodyDataResultList self = new ImageTranslationPlusResponseBodyDataResultList();
            return TeaModel.build(map, self);
        }

        public ImageTranslationPlusResponseBodyDataResultList setFileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
            return this;
        }
        public String getFileUrl() {
            return this.fileUrl;
        }

    }

    public static class ImageTranslationPlusResponseBodyDataUsageMap extends TeaModel {
        /**
         * <p>The number of processed images.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ProcessedImageCount")
        public Long processedImageCount;

        public static ImageTranslationPlusResponseBodyDataUsageMap build(java.util.Map<String, ?> map) throws Exception {
            ImageTranslationPlusResponseBodyDataUsageMap self = new ImageTranslationPlusResponseBodyDataUsageMap();
            return TeaModel.build(map, self);
        }

        public ImageTranslationPlusResponseBodyDataUsageMap setProcessedImageCount(Long processedImageCount) {
            this.processedImageCount = processedImageCount;
            return this;
        }
        public Long getProcessedImageCount() {
            return this.processedImageCount;
        }

    }

    public static class ImageTranslationPlusResponseBodyData extends TeaModel {
        /**
         * <p>The editor protocol information. This parameter is returned only when UseImageEditor is set to true.</p>
         */
        @NameInMap("GenFiles")
        public java.util.List<ImageTranslationPlusResponseBodyDataGenFiles> genFiles;

        /**
         * <p>The translated image result.</p>
         */
        @NameInMap("ResultList")
        public java.util.List<ImageTranslationPlusResponseBodyDataResultList> resultList;

        /**
         * <p>The ID of the asynchronous task. You can use this ID to poll the result by calling the queryTaskResult operation.</p>
         * 
         * <strong>example:</strong>
         * <p>task-abc123</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The usage information, which includes the number of processed images.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ProcessedImageCount&quot;:1}</p>
         */
        @NameInMap("UsageMap")
        public ImageTranslationPlusResponseBodyDataUsageMap usageMap;

        public static ImageTranslationPlusResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ImageTranslationPlusResponseBodyData self = new ImageTranslationPlusResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ImageTranslationPlusResponseBodyData setGenFiles(java.util.List<ImageTranslationPlusResponseBodyDataGenFiles> genFiles) {
            this.genFiles = genFiles;
            return this;
        }
        public java.util.List<ImageTranslationPlusResponseBodyDataGenFiles> getGenFiles() {
            return this.genFiles;
        }

        public ImageTranslationPlusResponseBodyData setResultList(java.util.List<ImageTranslationPlusResponseBodyDataResultList> resultList) {
            this.resultList = resultList;
            return this;
        }
        public java.util.List<ImageTranslationPlusResponseBodyDataResultList> getResultList() {
            return this.resultList;
        }

        public ImageTranslationPlusResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public ImageTranslationPlusResponseBodyData setUsageMap(ImageTranslationPlusResponseBodyDataUsageMap usageMap) {
            this.usageMap = usageMap;
            return this;
        }
        public ImageTranslationPlusResponseBodyDataUsageMap getUsageMap() {
            return this.usageMap;
        }

    }

}
