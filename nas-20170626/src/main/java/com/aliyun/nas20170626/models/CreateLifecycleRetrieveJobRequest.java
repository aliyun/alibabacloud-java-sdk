// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nas20170626.models;

import com.aliyun.tea.*;

public class CreateLifecycleRetrieveJobRequest extends TeaModel {
    /**
     * <p>The ID of the file system.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>31a8e4****</p>
     */
    @NameInMap("FileSystemId")
    public String fileSystemId;

    /**
     * <p>The list of directories or file paths to retrieve. You can specify up to 10 paths.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Paths.1=/pathway/doc1,Paths.2=/pathway/doc2</p>
     */
    @NameInMap("Paths")
    public java.util.List<String> paths;

    /**
     * <p>The tiered storage class. Valid values:</p>
     * <ul>
     * <li>InfrequentAccess: IA storage class.</li>
     * <li>Archive: Archive storage class.
     * Default value: InfrequentAccess.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>InfrequentAccess</p>
     */
    @NameInMap("StorageType")
    public String storageType;

    public static CreateLifecycleRetrieveJobRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateLifecycleRetrieveJobRequest self = new CreateLifecycleRetrieveJobRequest();
        return TeaModel.build(map, self);
    }

    public CreateLifecycleRetrieveJobRequest setFileSystemId(String fileSystemId) {
        this.fileSystemId = fileSystemId;
        return this;
    }
    public String getFileSystemId() {
        return this.fileSystemId;
    }

    public CreateLifecycleRetrieveJobRequest setPaths(java.util.List<String> paths) {
        this.paths = paths;
        return this;
    }
    public java.util.List<String> getPaths() {
        return this.paths;
    }

    public CreateLifecycleRetrieveJobRequest setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }
    public String getStorageType() {
        return this.storageType;
    }

}
