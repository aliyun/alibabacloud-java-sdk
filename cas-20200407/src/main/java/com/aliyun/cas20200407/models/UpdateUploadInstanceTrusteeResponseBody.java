// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class UpdateUploadInstanceTrusteeResponseBody extends TeaModel {
    /**
     * <p>The ID of the certificate.</p>
     * 
     * <strong>example:</strong>
     * <p>121345</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The instance ID of the external subordinate CA to be enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>cas-ivauto-hqito6</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The custom certificate name. The name can be up to 128 characters in length and can contain all types of characters, including letters, digits, and underscores.</p>
     * <blockquote>
     * <p>Certificate names must be unique for the same user.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cert_name</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>5890029B-938A-589E-98B9-3DEC7BA7C400</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The operation performed on the CA certificate. The value is fixed as <strong>REVOKE</strong>, which indicates that the CA certificate is revoked and the status of the CA certificate is changed to <strong>REVOKE</strong>.</p>
     * <blockquote>
     * <p>This operation is supported only when the current status of the CA certificate is <strong>ISSUE</strong>. You can call the <a href="https://help.aliyun.com/document_detail/465954.html">DescribeCACertificate</a> operation to query the current status of the CA certificate.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ISSUE</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>Specifies whether hosting is enabled. Valid values:</p>
     * <ul>
     * <li>1: Yes.</li>
     * <li>0: No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TrusteeFlag")
    public Integer trusteeFlag;

    public static UpdateUploadInstanceTrusteeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateUploadInstanceTrusteeResponseBody self = new UpdateUploadInstanceTrusteeResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateUploadInstanceTrusteeResponseBody setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateUploadInstanceTrusteeResponseBody setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public UpdateUploadInstanceTrusteeResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateUploadInstanceTrusteeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateUploadInstanceTrusteeResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public UpdateUploadInstanceTrusteeResponseBody setTrusteeFlag(Integer trusteeFlag) {
        this.trusteeFlag = trusteeFlag;
        return this;
    }
    public Integer getTrusteeFlag() {
        return this.trusteeFlag;
    }

}
