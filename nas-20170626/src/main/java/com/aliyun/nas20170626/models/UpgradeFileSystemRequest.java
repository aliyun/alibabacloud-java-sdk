// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nas20170626.models;

import com.aliyun.tea.*;

public class UpgradeFileSystemRequest extends TeaModel {
    /**
     * <p>The capacity of the file system after the expansion.</p>
     * <p>The new capacity must be greater than the original capacity of the file system. Unit: GiB.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("Capacity")
    public Long capacity;

    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the value, and you must make sure that the value is unique among different requests.</p>
     * <p>The client token can contain only ASCII characters and cannot exceed 64 characters in length. For more information, see <a href="https://help.aliyun.com/document_detail/25693.html">How to ensure idempotence</a>.</p>
     * <blockquote>
     * <p>If you do not specify this parameter, the system automatically uses the RequestId of the API request as the client token. The RequestId of each API request may be different.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-42665544****</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to perform a dry run on the request.</p>
     * <p>A dry run checks whether the parameters are valid and whether resources are available. The system does not actually perform the operation or generate fees.</p>
     * <p>Valid values:  </p>
     * <ul>
     * <li>true: performs a dry run. The system checks the required parameters, request format, service limits, and NAS resource availability. If the request fails the dry run, an error message is returned. If the request passes the dry run, the HTTP status code 200 is returned and the FileSystemId parameter is empty.  </li>
     * <li>false (default): sends a normal request and directly creates the instance after the request passes the check.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The ID of the file system.</p>
     * <ul>
     * <li>Extreme NAS: The ID must start with <code>extreme-</code>, such as extreme-0015****.</li>
     * <li>CPFS: The ID must start with <code>cpfs-</code>, such as cpfs-125487****.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>extreme-0015****</p>
     */
    @NameInMap("FileSystemId")
    public String fileSystemId;

    /**
     * <p>The read cache capacity.</p>
     * 
     * <strong>example:</strong>
     * <p>11264</p>
     */
    @NameInMap("ReadCacheCapacity")
    public Long readCacheCapacity;

    public static UpgradeFileSystemRequest build(java.util.Map<String, ?> map) throws Exception {
        UpgradeFileSystemRequest self = new UpgradeFileSystemRequest();
        return TeaModel.build(map, self);
    }

    public UpgradeFileSystemRequest setCapacity(Long capacity) {
        this.capacity = capacity;
        return this;
    }
    public Long getCapacity() {
        return this.capacity;
    }

    public UpgradeFileSystemRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpgradeFileSystemRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public UpgradeFileSystemRequest setFileSystemId(String fileSystemId) {
        this.fileSystemId = fileSystemId;
        return this;
    }
    public String getFileSystemId() {
        return this.fileSystemId;
    }

    public UpgradeFileSystemRequest setReadCacheCapacity(Long readCacheCapacity) {
        this.readCacheCapacity = readCacheCapacity;
        return this;
    }
    public Long getReadCacheCapacity() {
        return this.readCacheCapacity;
    }

}
