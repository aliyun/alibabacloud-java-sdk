// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nas20170626.models;

import com.aliyun.tea.*;

public class GetProtocolMountTargetResponseBody extends TeaModel {
    /**
     * <p>The token that is used to retrieve the next page of results when the returned results are truncated.</p>
     * 
     * <strong>example:</strong>
     * <p>M18xMA==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The information about the protocol service export directory.</p>
     */
    @NameInMap("ProtocolMountTarget")
    public GetProtocolMountTargetResponseBodyProtocolMountTarget protocolMountTarget;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>6299428C-3861-435D-AE54-9B330A00****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetProtocolMountTargetResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetProtocolMountTargetResponseBody self = new GetProtocolMountTargetResponseBody();
        return TeaModel.build(map, self);
    }

    public GetProtocolMountTargetResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public GetProtocolMountTargetResponseBody setProtocolMountTarget(GetProtocolMountTargetResponseBodyProtocolMountTarget protocolMountTarget) {
        this.protocolMountTarget = protocolMountTarget;
        return this;
    }
    public GetProtocolMountTargetResponseBodyProtocolMountTarget getProtocolMountTarget() {
        return this.protocolMountTarget;
    }

    public GetProtocolMountTargetResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetProtocolMountTargetResponseBodyProtocolMountTarget extends TeaModel {
        /**
         * <p>The name of the permission group.</p>
         * <p>Default permission group: DEFAULT_VPC_GROUP_NAME.</p>
         * 
         * <strong>example:</strong>
         * <p>DEFAULT_VPC_GROUP_NAME</p>
         */
        @NameInMap("AccessGroupName")
        public String accessGroupName;

        /**
         * <p>The time when the export directory was created.
         * Format: yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-12-22 17:49:25</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The description of the protocol service export directory.</p>
         * 
         * <strong>example:</strong>
         * <p>The description of the protocol service export directory</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the export directory.</p>
         * 
         * <strong>example:</strong>
         * <p>exp-19abf5beab8d****</p>
         */
        @NameInMap("ExportId")
        public String exportId;

        /**
         * <p>The Fileset ID.</p>
         * 
         * <strong>example:</strong>
         * <p>fset-299b4ca04de8****</p>
         */
        @NameInMap("FsetId")
        public String fsetId;

        /**
         * <p>The mount target type. Valid values: CPFS-NFS and NFS.</p>
         * 
         * <strong>example:</strong>
         * <p>CPFS-NFS</p>
         */
        @NameInMap("MountTargetType")
        public String mountTargetType;

        /**
         * <p>The path of the queried CPFS directory.</p>
         * <p>Format:</p>
         * <ul>
         * <li>The path must be 1 to 1,024 characters in length.</li>
         * <li>The path must be encoded in UTF-8.</li>
         * <li>The path must start and end with a forward slash (/). The root directory is <code>/</code>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>/</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The domain name of the protocol service export directory.</p>
         * 
         * <strong>example:</strong>
         * <p>cpfs-0229cb80bcc0****-x******.cn-*****.cpfs.aliyuncs.com</p>
         */
        @NameInMap("ProtocolMountTargetDomain")
        public String protocolMountTargetDomain;

        /**
         * <p>The protocol type of the file system.</p>
         * <p>Valid values:</p>
         * <ul>
         * <li>NFS: NFS protocol.</li>
         * <li>SMB: SMB protocol.</li>
         * <li>cpfs: The protocol type supported by CPFS file systems.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NFS</p>
         */
        @NameInMap("ProtocolType")
        public String protocolType;

        /**
         * <p>The status of the protocol service export directory. Valid values:</p>
         * <ul>
         * <li>CREATING: The export directory is being created.</li>
         * <li>AVAILABLE: The export directory is available.</li>
         * <li>MODIFYING: The export directory is being modified.</li>
         * <li>DELETING: The export directory is being deleted.</li>
         * <li>STOPPING: The export directory is being stopped.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The ID of the vSwitch to which the protocol service export directory belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-8vb2qjnxs6hiobzve****</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <p>The IDs of the vSwitches to which the protocol service export directory belongs.</p>
         */
        @NameInMap("VSwitchIds")
        public java.util.List<String> vSwitchIds;

        /**
         * <p>The ID of the VPC to which the protocol service export directory belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1h5mxoqfuo3xurf****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static GetProtocolMountTargetResponseBodyProtocolMountTarget build(java.util.Map<String, ?> map) throws Exception {
            GetProtocolMountTargetResponseBodyProtocolMountTarget self = new GetProtocolMountTargetResponseBodyProtocolMountTarget();
            return TeaModel.build(map, self);
        }

        public GetProtocolMountTargetResponseBodyProtocolMountTarget setAccessGroupName(String accessGroupName) {
            this.accessGroupName = accessGroupName;
            return this;
        }
        public String getAccessGroupName() {
            return this.accessGroupName;
        }

        public GetProtocolMountTargetResponseBodyProtocolMountTarget setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetProtocolMountTargetResponseBodyProtocolMountTarget setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetProtocolMountTargetResponseBodyProtocolMountTarget setExportId(String exportId) {
            this.exportId = exportId;
            return this;
        }
        public String getExportId() {
            return this.exportId;
        }

        public GetProtocolMountTargetResponseBodyProtocolMountTarget setFsetId(String fsetId) {
            this.fsetId = fsetId;
            return this;
        }
        public String getFsetId() {
            return this.fsetId;
        }

        public GetProtocolMountTargetResponseBodyProtocolMountTarget setMountTargetType(String mountTargetType) {
            this.mountTargetType = mountTargetType;
            return this;
        }
        public String getMountTargetType() {
            return this.mountTargetType;
        }

        public GetProtocolMountTargetResponseBodyProtocolMountTarget setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetProtocolMountTargetResponseBodyProtocolMountTarget setProtocolMountTargetDomain(String protocolMountTargetDomain) {
            this.protocolMountTargetDomain = protocolMountTargetDomain;
            return this;
        }
        public String getProtocolMountTargetDomain() {
            return this.protocolMountTargetDomain;
        }

        public GetProtocolMountTargetResponseBodyProtocolMountTarget setProtocolType(String protocolType) {
            this.protocolType = protocolType;
            return this;
        }
        public String getProtocolType() {
            return this.protocolType;
        }

        public GetProtocolMountTargetResponseBodyProtocolMountTarget setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetProtocolMountTargetResponseBodyProtocolMountTarget setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public GetProtocolMountTargetResponseBodyProtocolMountTarget setVSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        public GetProtocolMountTargetResponseBodyProtocolMountTarget setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

}
