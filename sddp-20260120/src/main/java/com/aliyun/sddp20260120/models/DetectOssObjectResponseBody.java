// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class DetectOssObjectResponseBody extends TeaModel {
    /**
     * <p>The reason for the detection failure. This parameter is returned when State is FAILED.</p>
     * 
     * <strong>example:</strong>
     * <p>The file scan timed out. Please submit a new scan.</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The unique identifier of the API request, which is used to troubleshoot request issues. A new request ID is generated for each call.</p>
     * 
     * <strong>example:</strong>
     * <p>8D293EB5-36A9-4C53-A71F-CC78D749E3AD</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The detection result of a single OSS object. This parameter is returned only when State is SUCCESS.</p>
     */
    @NameInMap("Result")
    public DetectOssObjectResponseBodyResult result;

    /**
     * <p>The ID of the detection result. Multiple queries for the same task share this ID. Pass it as ResultId in the next call.</p>
     * 
     * <strong>example:</strong>
     * <p>832bce4f-2bb5-40cb-9777-b4502ac955af</p>
     */
    @NameInMap("ResultId")
    public String resultId;

    /**
     * <p>The status of the task. PROCESSING indicates that the task is being processed and you can continue to query. SUCCESS indicates that the detection is successful and you can read Result. FAILED indicates that the detection failed and you can view ErrorMessage.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("State")
    public String state;

    public static DetectOssObjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DetectOssObjectResponseBody self = new DetectOssObjectResponseBody();
        return TeaModel.build(map, self);
    }

    public DetectOssObjectResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public DetectOssObjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DetectOssObjectResponseBody setResult(DetectOssObjectResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public DetectOssObjectResponseBodyResult getResult() {
        return this.result;
    }

    public DetectOssObjectResponseBody setResultId(String resultId) {
        this.resultId = resultId;
        return this;
    }
    public String getResultId() {
        return this.resultId;
    }

    public DetectOssObjectResponseBody setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public static class DetectOssObjectResponseBodyResultSensitiveData extends TeaModel {
        /**
         * <p>The category of the data matched by the rule. If no category name is returned, this field is an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>Device identifier</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>The number of times the rule is matched in the object, which may be greater than the number of samples in the Data array.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Count")
        public Long count;

        /**
         * <p>The list of samples matched by the rule, which may contain the original sensitive text. Avoid recording samples directly in logs.</p>
         */
        @NameInMap("Data")
        public java.util.List<String> data;

        /**
         * <p>The name of the matched detection rule.</p>
         * 
         * <strong>example:</strong>
         * <p>MAC address</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the matched detection rule.</p>
         * 
         * <strong>example:</strong>
         * <p>2675</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The sensitivity level of the data matched by the rule. For the overall risk level of the object, see RiskLevelId.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SensitiveLevel")
        public Long sensitiveLevel;

        public static DetectOssObjectResponseBodyResultSensitiveData build(java.util.Map<String, ?> map) throws Exception {
            DetectOssObjectResponseBodyResultSensitiveData self = new DetectOssObjectResponseBodyResultSensitiveData();
            return TeaModel.build(map, self);
        }

        public DetectOssObjectResponseBodyResultSensitiveData setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public DetectOssObjectResponseBodyResultSensitiveData setCount(Long count) {
            this.count = count;
            return this;
        }
        public Long getCount() {
            return this.count;
        }

        public DetectOssObjectResponseBodyResultSensitiveData setData(java.util.List<String> data) {
            this.data = data;
            return this;
        }
        public java.util.List<String> getData() {
            return this.data;
        }

        public DetectOssObjectResponseBodyResultSensitiveData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DetectOssObjectResponseBodyResultSensitiveData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public DetectOssObjectResponseBodyResultSensitiveData setSensitiveLevel(Long sensitiveLevel) {
            this.sensitiveLevel = sensitiveLevel;
            return this;
        }
        public Long getSensitiveLevel() {
            return this.sensitiveLevel;
        }

    }

    public static class DetectOssObjectResponseBodyResult extends TeaModel {
        /**
         * <p>The name of the bucket where the detected object is located.</p>
         * 
         * <strong>example:</strong>
         * <p>example-bucket</p>
         */
        @NameInMap("BucketName")
        public String bucketName;

        /**
         * <p>The ID of the file format determined by the detection engine.</p>
         * 
         * <strong>example:</strong>
         * <p>800021</p>
         */
        @NameInMap("Category")
        public Long category;

        /**
         * <p>The code of the category to which the file belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("FileCategoryCode")
        public Long fileCategoryCode;

        /**
         * <p>The MD5 digest of the file content.</p>
         * 
         * <strong>example:</strong>
         * <p>b8910f32add4d36365979687032deaf2</p>
         */
        @NameInMap("FileMd5")
        public String fileMd5;

        /**
         * <p>Indicates whether the object contains sensitive data. A value of true indicates that sensitive data is detected. A value of false indicates that no sensitive data is detected.</p>
         */
        @NameInMap("IsSensitive")
        public Boolean isSensitive;

        /**
         * <p>The MIME type of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>text/csv</p>
         */
        @NameInMap("MimeType")
        public String mimeType;

        /**
         * <p>The full name of the detected object, including the directory prefix.</p>
         * 
         * <strong>example:</strong>
         * <p>examples/devices.csv</p>
         */
        @NameInMap("ObjectKey")
        public String objectKey;

        /**
         * <p>The ID of the object risk level evaluated by the detection template.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RiskLevelId")
        public Long riskLevelId;

        /**
         * <p>The number of different detection rules matched by the object.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RuleCount")
        public Integer ruleCount;

        /**
         * <p>The total number of sensitive data samples returned by all rule hits. For the actual number of hits for each rule, see the corresponding Count.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("SensitiveCount")
        public Integer sensitiveCount;

        /**
         * <p>The detection details of the rule hits, including the number of hits and samples.</p>
         */
        @NameInMap("SensitiveData")
        public java.util.List<DetectOssObjectResponseBodyResultSensitiveData> sensitiveData;

        /**
         * <p>The size of the object, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>5321</p>
         */
        @NameInMap("Size")
        public Long size;

        /**
         * <p>The ID of the template actually used for this detection.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TemplateId")
        public Long templateId;

        public static DetectOssObjectResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            DetectOssObjectResponseBodyResult self = new DetectOssObjectResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public DetectOssObjectResponseBodyResult setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public DetectOssObjectResponseBodyResult setCategory(Long category) {
            this.category = category;
            return this;
        }
        public Long getCategory() {
            return this.category;
        }

        public DetectOssObjectResponseBodyResult setFileCategoryCode(Long fileCategoryCode) {
            this.fileCategoryCode = fileCategoryCode;
            return this;
        }
        public Long getFileCategoryCode() {
            return this.fileCategoryCode;
        }

        public DetectOssObjectResponseBodyResult setFileMd5(String fileMd5) {
            this.fileMd5 = fileMd5;
            return this;
        }
        public String getFileMd5() {
            return this.fileMd5;
        }

        public DetectOssObjectResponseBodyResult setIsSensitive(Boolean isSensitive) {
            this.isSensitive = isSensitive;
            return this;
        }
        public Boolean getIsSensitive() {
            return this.isSensitive;
        }

        public DetectOssObjectResponseBodyResult setMimeType(String mimeType) {
            this.mimeType = mimeType;
            return this;
        }
        public String getMimeType() {
            return this.mimeType;
        }

        public DetectOssObjectResponseBodyResult setObjectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }
        public String getObjectKey() {
            return this.objectKey;
        }

        public DetectOssObjectResponseBodyResult setRiskLevelId(Long riskLevelId) {
            this.riskLevelId = riskLevelId;
            return this;
        }
        public Long getRiskLevelId() {
            return this.riskLevelId;
        }

        public DetectOssObjectResponseBodyResult setRuleCount(Integer ruleCount) {
            this.ruleCount = ruleCount;
            return this;
        }
        public Integer getRuleCount() {
            return this.ruleCount;
        }

        public DetectOssObjectResponseBodyResult setSensitiveCount(Integer sensitiveCount) {
            this.sensitiveCount = sensitiveCount;
            return this;
        }
        public Integer getSensitiveCount() {
            return this.sensitiveCount;
        }

        public DetectOssObjectResponseBodyResult setSensitiveData(java.util.List<DetectOssObjectResponseBodyResultSensitiveData> sensitiveData) {
            this.sensitiveData = sensitiveData;
            return this;
        }
        public java.util.List<DetectOssObjectResponseBodyResultSensitiveData> getSensitiveData() {
            return this.sensitiveData;
        }

        public DetectOssObjectResponseBodyResult setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

        public DetectOssObjectResponseBodyResult setTemplateId(Long templateId) {
            this.templateId = templateId;
            return this;
        }
        public Long getTemplateId() {
            return this.templateId;
        }

    }

}
