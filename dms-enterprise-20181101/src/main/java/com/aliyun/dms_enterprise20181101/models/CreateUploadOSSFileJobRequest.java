// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CreateUploadOSSFileJobRequest extends TeaModel {
    /**
     * <p>The file name.</p>
     * <blockquote>
     * <p>The file name must end with .txt or .sql, such as test.txt.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test.sql</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The purpose of uploading the attachment. Valid values:</p>
     * <ul>
     * <li><strong>datacorrect</strong>: data change ticket</li>
     * <li><strong>order_info_attachment</strong>: ticket attachment</li>
     * <li><strong>big-file</strong>: batch data import</li>
     * <li><strong>sqlreview</strong>: SQL review</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>datacorrect</p>
     */
    @NameInMap("FileSource")
    public String fileSource;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can obtain the tenant ID by moving the pointer over the profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>-1</p>
     */
    @NameInMap("Tid")
    public Long tid;

    /**
     * <p>The OSS information.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("UploadTarget")
    public CreateUploadOSSFileJobRequestUploadTarget uploadTarget;

    public static CreateUploadOSSFileJobRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateUploadOSSFileJobRequest self = new CreateUploadOSSFileJobRequest();
        return TeaModel.build(map, self);
    }

    public CreateUploadOSSFileJobRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public CreateUploadOSSFileJobRequest setFileSource(String fileSource) {
        this.fileSource = fileSource;
        return this;
    }
    public String getFileSource() {
        return this.fileSource;
    }

    public CreateUploadOSSFileJobRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

    public CreateUploadOSSFileJobRequest setUploadTarget(CreateUploadOSSFileJobRequestUploadTarget uploadTarget) {
        this.uploadTarget = uploadTarget;
        return this;
    }
    public CreateUploadOSSFileJobRequestUploadTarget getUploadTarget() {
        return this.uploadTarget;
    }

    public static class CreateUploadOSSFileJobRequestUploadTarget extends TeaModel {
        /**
         * <p>The unique identifier of the OSS bucket.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test_bucket</p>
         */
        @NameInMap("BucketName")
        public String bucketName;

        /**
         * <p>The OSS endpoint.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://oss-cn-hangzhou.aliyuncs.com">http://oss-cn-hangzhou.aliyuncs.com</a></p>
         */
        @NameInMap("Endpoint")
        public String endpoint;

        /**
         * <p>The name of the OSS object.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test.sql</p>
         */
        @NameInMap("ObjectName")
        public String objectName;

        public static CreateUploadOSSFileJobRequestUploadTarget build(java.util.Map<String, ?> map) throws Exception {
            CreateUploadOSSFileJobRequestUploadTarget self = new CreateUploadOSSFileJobRequestUploadTarget();
            return TeaModel.build(map, self);
        }

        public CreateUploadOSSFileJobRequestUploadTarget setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public CreateUploadOSSFileJobRequestUploadTarget setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public CreateUploadOSSFileJobRequestUploadTarget setObjectName(String objectName) {
            this.objectName = objectName;
            return this;
        }
        public String getObjectName() {
            return this.objectName;
        }

    }

}
