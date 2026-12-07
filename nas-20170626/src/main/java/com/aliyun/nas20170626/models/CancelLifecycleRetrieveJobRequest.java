// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nas20170626.models;

import com.aliyun.tea.*;

public class CancelLifecycleRetrieveJobRequest extends TeaModel {
    /**
     * <p>The ID of the file system.</p>
     * 
     * <strong>example:</strong>
     * <p>bmcpfs-xxxx</p>
     */
    @NameInMap("FileSystemId")
    public String fileSystemId;

    /**
     * <p>The ID of the data retrieval task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>lrj-nfstest-ia-160****853-hshvw</p>
     */
    @NameInMap("JobId")
    public String jobId;

    public static CancelLifecycleRetrieveJobRequest build(java.util.Map<String, ?> map) throws Exception {
        CancelLifecycleRetrieveJobRequest self = new CancelLifecycleRetrieveJobRequest();
        return TeaModel.build(map, self);
    }

    public CancelLifecycleRetrieveJobRequest setFileSystemId(String fileSystemId) {
        this.fileSystemId = fileSystemId;
        return this;
    }
    public String getFileSystemId() {
        return this.fileSystemId;
    }

    public CancelLifecycleRetrieveJobRequest setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

}
