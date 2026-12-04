// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.paistudio20220112.models;

import com.aliyun.tea.*;

public class ListStorageAccessPointsResponseBody extends TeaModel {
    /**
     * <p>The access point options for the specified role in the target file system.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("AccessPoints")
    public java.util.List<ListStorageAccessPointsResponseBodyAccessPoints> accessPoints;

    /**
     * <p>Always returns the actual page number used. If the page number exceeds the last page, the list is empty, but TotalCount still represents the total number of matched items.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>Always returns the actual page size used, which may be greater than the actual number of entries returned on the current page.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The unique identifier of the request, which is used to locate and troubleshoot issues.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>A323836B-5BC6-45A6-8048-60675C23D67E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of access points for which the role has mount permissions and that match the keyword.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListStorageAccessPointsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListStorageAccessPointsResponseBody self = new ListStorageAccessPointsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListStorageAccessPointsResponseBody setAccessPoints(java.util.List<ListStorageAccessPointsResponseBodyAccessPoints> accessPoints) {
        this.accessPoints = accessPoints;
        return this;
    }
    public java.util.List<ListStorageAccessPointsResponseBodyAccessPoints> getAccessPoints() {
        return this.accessPoints;
    }

    public ListStorageAccessPointsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListStorageAccessPointsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListStorageAccessPointsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListStorageAccessPointsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListStorageAccessPointsResponseBodyAccessPointsRootDirectory extends TeaModel {
        /**
         * <p>The path of the root directory.</p>
         * 
         * <strong>example:</strong>
         * <p>/data</p>
         */
        @NameInMap("RootPath")
        public String rootPath;

        /**
         * <p>The status of the root directory. The original NAS value is preserved.</p>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        @NameInMap("RootPathStatus")
        public String rootPathStatus;

        public static ListStorageAccessPointsResponseBodyAccessPointsRootDirectory build(java.util.Map<String, ?> map) throws Exception {
            ListStorageAccessPointsResponseBodyAccessPointsRootDirectory self = new ListStorageAccessPointsResponseBodyAccessPointsRootDirectory();
            return TeaModel.build(map, self);
        }

        public ListStorageAccessPointsResponseBodyAccessPointsRootDirectory setRootPath(String rootPath) {
            this.rootPath = rootPath;
            return this;
        }
        public String getRootPath() {
            return this.rootPath;
        }

        public ListStorageAccessPointsResponseBodyAccessPointsRootDirectory setRootPathStatus(String rootPathStatus) {
            this.rootPathStatus = rootPathStatus;
            return this;
        }
        public String getRootPathStatus() {
            return this.rootPathStatus;
        }

    }

    public static class ListStorageAccessPointsResponseBodyAccessPointsTags extends TeaModel {
        /**
         * <p>The key of the tag.</p>
         * 
         * <strong>example:</strong>
         * <p>team</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value of the tag.</p>
         * 
         * <strong>example:</strong>
         * <p>ml</p>
         */
        @NameInMap("Value")
        public String value;

        public static ListStorageAccessPointsResponseBodyAccessPointsTags build(java.util.Map<String, ?> map) throws Exception {
            ListStorageAccessPointsResponseBodyAccessPointsTags self = new ListStorageAccessPointsResponseBodyAccessPointsTags();
            return TeaModel.build(map, self);
        }

        public ListStorageAccessPointsResponseBodyAccessPointsTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListStorageAccessPointsResponseBodyAccessPointsTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListStorageAccessPointsResponseBodyAccessPoints extends TeaModel {
        /**
         * <p>The ARN of the access point returned by NAS, which is the same as AccessPointArn.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:nas:cn-hangzhou:1042612830144667:filesystem/bmcpfs-290tacda0jlotrqhssi:cpfsaccesspoint/ap-2hp2f5qo8qm4hhv5c</p>
         */
        @NameInMap("ARN")
        public String ARN;

        /**
         * <p>The full ARN of the access point.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:nas:cn-hangzhou:1042612830144667:filesystem/bmcpfs-290tacda0jlotrqhssi:cpfsaccesspoint/ap-2hp2f5qo8qm4hhv5c</p>
         */
        @NameInMap("AccessPointArn")
        public String accessPointArn;

        /**
         * <p>The ID of the access point.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-2hp2f5qo8qm4hhv5c</p>
         */
        @NameInMap("AccessPointId")
        public String accessPointId;

        /**
         * <p>Indicates whether the role has write permissions for the access point. This write capability prompt is generated based on the RAM batch authentication result of the selected role and may come from a short-term cache. Actual write permissions must still be verified when a task is submitted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CanWrite")
        public Boolean canWrite;

        /**
         * <p>The time when the NAS resource was created. The value is a UTC ISO 8601 string.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-29T14:35:00Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The description of the NAS access point, which is used as the display name of the access point.</p>
         * 
         * <strong>example:</strong>
         * <p>training-data</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The file system ID.</p>
         * 
         * <strong>example:</strong>
         * <p>bmcpfs-290tacda0jlotrqhssi</p>
         */
        @NameInMap("FileSystemId")
        public String fileSystemId;

        /**
         * <p>The time when the NAS resource was modified. The value is a UTC ISO 8601 string.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-29T14:35:01Z</p>
         */
        @NameInMap("ModifyTime")
        public String modifyTime;

        /**
         * <p>The region to which the access point belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The root directory information of the NAS access point.</p>
         */
        @NameInMap("RootDirectory")
        public ListStorageAccessPointsResponseBodyAccessPointsRootDirectory rootDirectory;

        /**
         * <p>The status of the NAS access point. The original value and case are preserved and are not changed based on CanWrite.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The list of NAS tags. The value can be null if NAS does not return tags.</p>
         */
        @NameInMap("Tags")
        public java.util.List<ListStorageAccessPointsResponseBodyAccessPointsTags> tags;

        public static ListStorageAccessPointsResponseBodyAccessPoints build(java.util.Map<String, ?> map) throws Exception {
            ListStorageAccessPointsResponseBodyAccessPoints self = new ListStorageAccessPointsResponseBodyAccessPoints();
            return TeaModel.build(map, self);
        }

        public ListStorageAccessPointsResponseBodyAccessPoints setARN(String ARN) {
            this.ARN = ARN;
            return this;
        }
        public String getARN() {
            return this.ARN;
        }

        public ListStorageAccessPointsResponseBodyAccessPoints setAccessPointArn(String accessPointArn) {
            this.accessPointArn = accessPointArn;
            return this;
        }
        public String getAccessPointArn() {
            return this.accessPointArn;
        }

        public ListStorageAccessPointsResponseBodyAccessPoints setAccessPointId(String accessPointId) {
            this.accessPointId = accessPointId;
            return this;
        }
        public String getAccessPointId() {
            return this.accessPointId;
        }

        public ListStorageAccessPointsResponseBodyAccessPoints setCanWrite(Boolean canWrite) {
            this.canWrite = canWrite;
            return this;
        }
        public Boolean getCanWrite() {
            return this.canWrite;
        }

        public ListStorageAccessPointsResponseBodyAccessPoints setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListStorageAccessPointsResponseBodyAccessPoints setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListStorageAccessPointsResponseBodyAccessPoints setFileSystemId(String fileSystemId) {
            this.fileSystemId = fileSystemId;
            return this;
        }
        public String getFileSystemId() {
            return this.fileSystemId;
        }

        public ListStorageAccessPointsResponseBodyAccessPoints setModifyTime(String modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public String getModifyTime() {
            return this.modifyTime;
        }

        public ListStorageAccessPointsResponseBodyAccessPoints setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListStorageAccessPointsResponseBodyAccessPoints setRootDirectory(ListStorageAccessPointsResponseBodyAccessPointsRootDirectory rootDirectory) {
            this.rootDirectory = rootDirectory;
            return this;
        }
        public ListStorageAccessPointsResponseBodyAccessPointsRootDirectory getRootDirectory() {
            return this.rootDirectory;
        }

        public ListStorageAccessPointsResponseBodyAccessPoints setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListStorageAccessPointsResponseBodyAccessPoints setTags(java.util.List<ListStorageAccessPointsResponseBodyAccessPointsTags> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<ListStorageAccessPointsResponseBodyAccessPointsTags> getTags() {
            return this.tags;
        }

    }

}
