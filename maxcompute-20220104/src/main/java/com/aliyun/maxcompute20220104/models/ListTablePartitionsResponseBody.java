// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListTablePartitionsResponseBody extends TeaModel {
    /**
     * <p>The table partitions and pagination information for the current page.</p>
     */
    @NameInMap("data")
    public ListTablePartitionsResponseBodyData data;

    /**
     * <p>The ID of the request. You can use this ID to query request logs and troubleshoot exceptions.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListTablePartitionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTablePartitionsResponseBody self = new ListTablePartitionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTablePartitionsResponseBody setData(ListTablePartitionsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListTablePartitionsResponseBodyData getData() {
        return this.data;
    }

    public ListTablePartitionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListTablePartitionsResponseBodyDataPartitions extends TeaModel {
        /**
         * <p>The creation time of the partition. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1793520000000</p>
         */
        @NameInMap("creationTime")
        public Long creationTime;

        /**
         * <p>The last access time of the partition data. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1793520000000</p>
         */
        @NameInMap("lastAccessTime")
        public Long lastAccessTime;

        /**
         * <p>The last modification time of the partition metadata. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1793520000000</p>
         */
        @NameInMap("lastDDLTime")
        public Long lastDDLTime;

        /**
         * <p>The last modification time of the partition data. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1793520000000</p>
         */
        @NameInMap("lastModifiedTime")
        public Long lastModifiedTime;

        /**
         * <p>The partition specification.</p>
         * 
         * <strong>example:</strong>
         * <p>ds=20261101</p>
         */
        @NameInMap("partitionSpec")
        public String partitionSpec;

        /**
         * <p>The physical storage size of the partition, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("physicalSize")
        public Long physicalSize;

        /**
         * <p>The logical data size of the partition, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("size")
        public Long size;

        public static ListTablePartitionsResponseBodyDataPartitions build(java.util.Map<String, ?> map) throws Exception {
            ListTablePartitionsResponseBodyDataPartitions self = new ListTablePartitionsResponseBodyDataPartitions();
            return TeaModel.build(map, self);
        }

        public ListTablePartitionsResponseBodyDataPartitions setCreationTime(Long creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public Long getCreationTime() {
            return this.creationTime;
        }

        public ListTablePartitionsResponseBodyDataPartitions setLastAccessTime(Long lastAccessTime) {
            this.lastAccessTime = lastAccessTime;
            return this;
        }
        public Long getLastAccessTime() {
            return this.lastAccessTime;
        }

        public ListTablePartitionsResponseBodyDataPartitions setLastDDLTime(Long lastDDLTime) {
            this.lastDDLTime = lastDDLTime;
            return this;
        }
        public Long getLastDDLTime() {
            return this.lastDDLTime;
        }

        public ListTablePartitionsResponseBodyDataPartitions setLastModifiedTime(Long lastModifiedTime) {
            this.lastModifiedTime = lastModifiedTime;
            return this;
        }
        public Long getLastModifiedTime() {
            return this.lastModifiedTime;
        }

        public ListTablePartitionsResponseBodyDataPartitions setPartitionSpec(String partitionSpec) {
            this.partitionSpec = partitionSpec;
            return this;
        }
        public String getPartitionSpec() {
            return this.partitionSpec;
        }

        public ListTablePartitionsResponseBodyDataPartitions setPhysicalSize(Long physicalSize) {
            this.physicalSize = physicalSize;
            return this;
        }
        public Long getPhysicalSize() {
            return this.physicalSize;
        }

        public ListTablePartitionsResponseBodyDataPartitions setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

    }

    public static class ListTablePartitionsResponseBodyData extends TeaModel {
        /**
         * <p>The pagination cursor for the next page. An empty value indicates that there are no more pages for the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>example_next_marker</p>
         */
        @NameInMap("marker")
        public String marker;

        /**
         * <p>The number of entries returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("maxItem")
        public Integer maxItem;

        /**
         * <p>The list of partitions on the current page.</p>
         */
        @NameInMap("partitions")
        public java.util.List<ListTablePartitionsResponseBodyDataPartitions> partitions;

        public static ListTablePartitionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListTablePartitionsResponseBodyData self = new ListTablePartitionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListTablePartitionsResponseBodyData setMarker(String marker) {
            this.marker = marker;
            return this;
        }
        public String getMarker() {
            return this.marker;
        }

        public ListTablePartitionsResponseBodyData setMaxItem(Integer maxItem) {
            this.maxItem = maxItem;
            return this;
        }
        public Integer getMaxItem() {
            return this.maxItem;
        }

        public ListTablePartitionsResponseBodyData setPartitions(java.util.List<ListTablePartitionsResponseBodyDataPartitions> partitions) {
            this.partitions = partitions;
            return this;
        }
        public java.util.List<ListTablePartitionsResponseBodyDataPartitions> getPartitions() {
            return this.partitions;
        }

    }

}
