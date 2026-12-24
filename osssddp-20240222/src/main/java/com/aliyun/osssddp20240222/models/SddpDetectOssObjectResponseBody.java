// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpDetectOssObjectResponseBody extends TeaModel {
    /**
     * <p>The cause returned when the identification task fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The file scan timed out. Please submit a new scan.</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The unique identifier of the request. You can use the ID to query call records.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The single-file identification results. This parameter is returned only when State is SUCCESS.</p>
     */
    @NameInMap("Result")
    public SddpDetectOssObjectResponseBodyResult result;

    /**
     * <p>The result ID of the identification task. Pass this ID back as the ResultId request parameter when you query the results.</p>
     * 
     * <strong>example:</strong>
     * <p>6ba7b811-9dad-41d1-80b4-00c04fd430c8</p>
     */
    @NameInMap("ResultId")
    public String resultId;

    /**
     * <p>The asynchronous status of the single-file identification task. This status determines whether to continue querying the results. Valid values:</p>
     * <ul>
     * <li><code>PROCESSING</code>: The task is submitted or being processed. Retain the ResultId and continue to query the results by using the same region, bucket, and object name.</li>
     * <li><code>SUCCESS</code>: The identification task is complete. Read Result to obtain the hit data and risk level.</li>
     * <li><code>FAILED</code>: The identification task failed. Read ErrorMessage and check object access or file format, or resubmit the task based on the cause.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PROCESSING</p>
     */
    @NameInMap("State")
    public String state;

    public static SddpDetectOssObjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpDetectOssObjectResponseBody self = new SddpDetectOssObjectResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpDetectOssObjectResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public SddpDetectOssObjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SddpDetectOssObjectResponseBody setResult(SddpDetectOssObjectResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public SddpDetectOssObjectResponseBodyResult getResult() {
        return this.result;
    }

    public SddpDetectOssObjectResponseBody setResultId(String resultId) {
        this.resultId = resultId;
        return this;
    }
    public String getResultId() {
        return this.resultId;
    }

    public SddpDetectOssObjectResponseBody setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public static class SddpDetectOssObjectResponseBodyResultSensitiveData extends TeaModel {
        /**
         * <p>The data category of the hit entry.</p>
         * 
         * <strong>example:</strong>
         * <p>Email</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>The number of times the rule is hit.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("Count")
        public Long count;

        /**
         * <p>The hit samples returned for the entry.</p>
         */
        @NameInMap("Data")
        public java.util.List<String> data;

        /**
         * <p>The description of the hit data category or rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Email address</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the identification rule associated with the hit entry.</p>
         * 
         * <strong>example:</strong>
         * <p>2601</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The sensitivity level of the hit entry.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("SensitiveLevel")
        public Long sensitiveLevel;

        public static SddpDetectOssObjectResponseBodyResultSensitiveData build(java.util.Map<String, ?> map) throws Exception {
            SddpDetectOssObjectResponseBodyResultSensitiveData self = new SddpDetectOssObjectResponseBodyResultSensitiveData();
            return TeaModel.build(map, self);
        }

        public SddpDetectOssObjectResponseBodyResultSensitiveData setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public SddpDetectOssObjectResponseBodyResultSensitiveData setCount(Long count) {
            this.count = count;
            return this;
        }
        public Long getCount() {
            return this.count;
        }

        public SddpDetectOssObjectResponseBodyResultSensitiveData setData(java.util.List<String> data) {
            this.data = data;
            return this;
        }
        public java.util.List<String> getData() {
            return this.data;
        }

        public SddpDetectOssObjectResponseBodyResultSensitiveData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public SddpDetectOssObjectResponseBodyResultSensitiveData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public SddpDetectOssObjectResponseBodyResultSensitiveData setSensitiveLevel(Long sensitiveLevel) {
            this.sensitiveLevel = sensitiveLevel;
            return this;
        }
        public Long getSensitiveLevel() {
            return this.sensitiveLevel;
        }

    }

    public static class SddpDetectOssObjectResponseBodyResult extends TeaModel {
        /**
         * <p>The name of the OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>example-archive</p>
         */
        @NameInMap("BucketName")
        public String bucketName;

        /**
         * <p>The file format ID determined by the identification engine.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Category")
        public Long category;

        /**
         * <p>The file category code. You can call SddpListFileCategories to obtain this code.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("FileCategoryCode")
        public Long fileCategoryCode;

        /**
         * <p>The MD5 digest of the object content.</p>
         * 
         * <strong>example:</strong>
         * <p>57a449cbbe0cdd5ce7ef446aa96fbda1</p>
         */
        @NameInMap("FileMd5")
        public String fileMd5;

        /**
         * <p>Specifies whether sensitive data is identified. A value of true indicates that sensitive data is identified.</p>
         */
        @NameInMap("IsSensitive")
        public Boolean isSensitive;

        /**
         * <p>The MIME type of the object.</p>
         * 
         * <strong>example:</strong>
         * <p>application/pdf</p>
         */
        @NameInMap("MimeType")
        public String mimeType;

        /**
         * <p>The full name of the object, including the directory prefix. The object key is case-sensitive.</p>
         * 
         * <strong>example:</strong>
         * <p>reports/2026/summary.pdf</p>
         */
        @NameInMap("ObjectKey")
        public String objectKey;

        /**
         * <p>The risk level ID. ID <code>1</code> corresponds to <code>S0</code>, and IDs <code>2</code> to <code>11</code> correspond to <code>S1</code> to <code>S10</code> in sequence. A larger number indicates a higher risk level.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RiskLevelId")
        public Long riskLevelId;

        /**
         * <p>The number of identification rules hit by the object.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RuleCount")
        public Integer ruleCount;

        /**
         * <p>The number of sensitive data entries hit in the object.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("SensitiveCount")
        public Integer sensitiveCount;

        /**
         * <p>The hit sensitive data entries, including the identification rules and hit information.</p>
         */
        @NameInMap("SensitiveData")
        public java.util.List<SddpDetectOssObjectResponseBodyResultSensitiveData> sensitiveData;

        /**
         * <p>The size of the object. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1048576</p>
         */
        @NameInMap("Size")
        public Long size;

        /**
         * <p>The ID of the identification template used for OSS.</p>
         * 
         * <strong>example:</strong>
         * <p>99</p>
         */
        @NameInMap("TemplateId")
        public Long templateId;

        public static SddpDetectOssObjectResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            SddpDetectOssObjectResponseBodyResult self = new SddpDetectOssObjectResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public SddpDetectOssObjectResponseBodyResult setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public SddpDetectOssObjectResponseBodyResult setCategory(Long category) {
            this.category = category;
            return this;
        }
        public Long getCategory() {
            return this.category;
        }

        public SddpDetectOssObjectResponseBodyResult setFileCategoryCode(Long fileCategoryCode) {
            this.fileCategoryCode = fileCategoryCode;
            return this;
        }
        public Long getFileCategoryCode() {
            return this.fileCategoryCode;
        }

        public SddpDetectOssObjectResponseBodyResult setFileMd5(String fileMd5) {
            this.fileMd5 = fileMd5;
            return this;
        }
        public String getFileMd5() {
            return this.fileMd5;
        }

        public SddpDetectOssObjectResponseBodyResult setIsSensitive(Boolean isSensitive) {
            this.isSensitive = isSensitive;
            return this;
        }
        public Boolean getIsSensitive() {
            return this.isSensitive;
        }

        public SddpDetectOssObjectResponseBodyResult setMimeType(String mimeType) {
            this.mimeType = mimeType;
            return this;
        }
        public String getMimeType() {
            return this.mimeType;
        }

        public SddpDetectOssObjectResponseBodyResult setObjectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }
        public String getObjectKey() {
            return this.objectKey;
        }

        public SddpDetectOssObjectResponseBodyResult setRiskLevelId(Long riskLevelId) {
            this.riskLevelId = riskLevelId;
            return this;
        }
        public Long getRiskLevelId() {
            return this.riskLevelId;
        }

        public SddpDetectOssObjectResponseBodyResult setRuleCount(Integer ruleCount) {
            this.ruleCount = ruleCount;
            return this;
        }
        public Integer getRuleCount() {
            return this.ruleCount;
        }

        public SddpDetectOssObjectResponseBodyResult setSensitiveCount(Integer sensitiveCount) {
            this.sensitiveCount = sensitiveCount;
            return this;
        }
        public Integer getSensitiveCount() {
            return this.sensitiveCount;
        }

        public SddpDetectOssObjectResponseBodyResult setSensitiveData(java.util.List<SddpDetectOssObjectResponseBodyResultSensitiveData> sensitiveData) {
            this.sensitiveData = sensitiveData;
            return this;
        }
        public java.util.List<SddpDetectOssObjectResponseBodyResultSensitiveData> getSensitiveData() {
            return this.sensitiveData;
        }

        public SddpDetectOssObjectResponseBodyResult setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

        public SddpDetectOssObjectResponseBodyResult setTemplateId(Long templateId) {
            this.templateId = templateId;
            return this;
        }
        public Long getTemplateId() {
            return this.templateId;
        }

    }

}
