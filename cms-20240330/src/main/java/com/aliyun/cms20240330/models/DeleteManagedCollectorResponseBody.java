// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteManagedCollectorResponseBody extends TeaModel {
    /**
     * <p>The instance identity of the managed Collector. This value is returned by the create operation. Use the same instance identity for query, update, and delete operations.</p>
     * 
     * <strong>example:</strong>
     * <p>mc-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("collectorId")
    public String collectorId;

    /**
     * <p>The unique ID of the request, used to locate server-side requests and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The instance revision number, which indicates the instance change revision accepted by the control plane. When updating the instance, pass the current value obtained from the query to expectedVersion.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("revision")
    public Long revision;

    /**
     * <p>Instance status of the instance. Valid values:</p>
     * <ul>
     * <li>Creating: The instance is being created.</li>
     * <li>Running: The instance is running.</li>
     * <li>Updating: The instance is being updated.</li>
     * <li>Failed: The instance failed.</li>
     * <li>Deleting: The instance is being deleted.</li>
     * <li>Deleted: The instance is deleted.
     * Instance status returned after an operation is accepted does not indicate that the asynchronous deployment or cleanup is complete.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Deleting</p>
     */
    @NameInMap("status")
    public String status;

    public static DeleteManagedCollectorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteManagedCollectorResponseBody self = new DeleteManagedCollectorResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteManagedCollectorResponseBody setCollectorId(String collectorId) {
        this.collectorId = collectorId;
        return this;
    }
    public String getCollectorId() {
        return this.collectorId;
    }

    public DeleteManagedCollectorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteManagedCollectorResponseBody setRevision(Long revision) {
        this.revision = revision;
        return this;
    }
    public Long getRevision() {
        return this.revision;
    }

    public DeleteManagedCollectorResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
