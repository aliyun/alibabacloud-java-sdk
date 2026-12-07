// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nas20170626.models;

import com.aliyun.tea.*;

public class RetryLifecycleRetrieveJobRequest extends TeaModel {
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
     * <p><strong>Scenarios</strong></p>
     * <p>You can call this operation to retry a data retrieval task when the task enters the <code>failed</code> state. Common causes for a task to enter the <code>failed</code> state include:</p>
     * <ul>
     * <li>Backend errors occur during data retrieval from the Infrequent Access (IA) or Archive storage class.</li>
     * <li>The data retrieval request times out.</li>
     * <li>Temporary faults in the storage layer or network exceptions.</li>
     * </ul>
     * <p><strong>Before you begin</strong></p>
     * <p>Before calling this operation, call <a href="https://www.alibabacloud.com/help/en/nas/developer-reference/api-nas-2017-06-26-listlifecycleretrievejobs">ListLifecycleRetrieveJobs</a> to query the task list, confirm that the target task is in the <code>failed</code> state, and obtain the JobId of the task to retry.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>lrj-nfstest-ia-160****853-hshvw</p>
     */
    @NameInMap("JobId")
    public String jobId;

    public static RetryLifecycleRetrieveJobRequest build(java.util.Map<String, ?> map) throws Exception {
        RetryLifecycleRetrieveJobRequest self = new RetryLifecycleRetrieveJobRequest();
        return TeaModel.build(map, self);
    }

    public RetryLifecycleRetrieveJobRequest setFileSystemId(String fileSystemId) {
        this.fileSystemId = fileSystemId;
        return this;
    }
    public String getFileSystemId() {
        return this.fileSystemId;
    }

    public RetryLifecycleRetrieveJobRequest setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

}
