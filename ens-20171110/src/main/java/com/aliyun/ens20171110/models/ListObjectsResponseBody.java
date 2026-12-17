// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class ListObjectsResponseBody extends TeaModel {
    /**
     * <p>The name of the bucket.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("BucketName")
    public String bucketName;

    /**
     * <p>The common prefixes. If the Delimiter parameter is specified in the request, the response contains the CommonPrefixes element. This element indicates a collection of object names that share the same prefix up to the delimiter.</p>
     */
    @NameInMap("CommonPrefixes")
    public java.util.List<String> commonPrefixes;

    /**
     * <p>The list of object metadata.</p>
     */
    @NameInMap("Contents")
    public java.util.List<ListObjectsResponseBodyContents> contents;

    /**
     * <p>The continuation token used for the current listing operation.</p>
     * 
     * <strong>example:</strong>
     * <p>test1.txt</p>
     */
    @NameInMap("ContinuationToken")
    public String continuationToken;

    /**
     * <p>The character used to group object names.</p>
     * 
     * <strong>example:</strong>
     * <p>/</p>
     */
    @NameInMap("Delimiter")
    public String delimiter;

    /**
     * <p>The encoding type used in the response.</p>
     * 
     * <strong>example:</strong>
     * <p>N/A</p>
     */
    @NameInMap("EncodingType")
    public String encodingType;

    /**
     * <p>Indicates whether the listing is truncated.</p>
     * <ul>
     * <li><p><strong>false</strong>: The listing is not truncated.</p>
     * </li>
     * <li><p><strong>true</strong>: The listing is truncated.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsTruncated")
    public Boolean isTruncated;

    /**
     * <p>The number of keys returned in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("KeyCount")
    public Long keyCount;

    /**
     * <p>The starting point for the current listing.</p>
     * 
     * <strong>example:</strong>
     * <p>ceshi.txt1617853707991</p>
     */
    @NameInMap("Marker")
    public String marker;

    /**
     * <p>The maximum number of objects to list.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxKeys")
    public Long maxKeys;

    /**
     * <p>The continuation token for the next listing.</p>
     * 
     * <strong>example:</strong>
     * <p>CgJiYw--</p>
     */
    @NameInMap("NextContinuationToken")
    public String nextContinuationToken;

    /**
     * <p>The starting point for the next listing.</p>
     * 
     * <strong>example:</strong>
     * <p>ceshi.txt1617853707991</p>
     */
    @NameInMap("NextMarker")
    public String nextMarker;

    /**
     * <p>The prefix of the current query result.</p>
     * 
     * <strong>example:</strong>
     * <p>b</p>
     */
    @NameInMap("Prefix")
    public String prefix;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>4833C4AC-9396-458C-8F25-1D701334E560</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListObjectsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListObjectsResponseBody self = new ListObjectsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListObjectsResponseBody setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public ListObjectsResponseBody setCommonPrefixes(java.util.List<String> commonPrefixes) {
        this.commonPrefixes = commonPrefixes;
        return this;
    }
    public java.util.List<String> getCommonPrefixes() {
        return this.commonPrefixes;
    }

    public ListObjectsResponseBody setContents(java.util.List<ListObjectsResponseBodyContents> contents) {
        this.contents = contents;
        return this;
    }
    public java.util.List<ListObjectsResponseBodyContents> getContents() {
        return this.contents;
    }

    public ListObjectsResponseBody setContinuationToken(String continuationToken) {
        this.continuationToken = continuationToken;
        return this;
    }
    public String getContinuationToken() {
        return this.continuationToken;
    }

    public ListObjectsResponseBody setDelimiter(String delimiter) {
        this.delimiter = delimiter;
        return this;
    }
    public String getDelimiter() {
        return this.delimiter;
    }

    public ListObjectsResponseBody setEncodingType(String encodingType) {
        this.encodingType = encodingType;
        return this;
    }
    public String getEncodingType() {
        return this.encodingType;
    }

    public ListObjectsResponseBody setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }
    public Boolean getIsTruncated() {
        return this.isTruncated;
    }

    public ListObjectsResponseBody setKeyCount(Long keyCount) {
        this.keyCount = keyCount;
        return this;
    }
    public Long getKeyCount() {
        return this.keyCount;
    }

    public ListObjectsResponseBody setMarker(String marker) {
        this.marker = marker;
        return this;
    }
    public String getMarker() {
        return this.marker;
    }

    public ListObjectsResponseBody setMaxKeys(Long maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }
    public Long getMaxKeys() {
        return this.maxKeys;
    }

    public ListObjectsResponseBody setNextContinuationToken(String nextContinuationToken) {
        this.nextContinuationToken = nextContinuationToken;
        return this;
    }
    public String getNextContinuationToken() {
        return this.nextContinuationToken;
    }

    public ListObjectsResponseBody setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }
    public String getNextMarker() {
        return this.nextMarker;
    }

    public ListObjectsResponseBody setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }
    public String getPrefix() {
        return this.prefix;
    }

    public ListObjectsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListObjectsResponseBodyContents extends TeaModel {
        /**
         * <p>The ETag that is generated when the object is created to identify the object content.</p>
         * <ul>
         * <li><p>For an object created by a PutObject request, the ETag value is the MD5 hash of the object content.</p>
         * </li>
         * <li><p>For an object created by other methods, the ETag value is the UUID of the object content.</p>
         * </li>
         * <li><p>You can use the ETag value to check whether the object content has changed. Do not use the ETag value as the MD5 hash to verify data integrity.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>5B3C1A2E053D763E1B002CC607C5****</p>
         */
        @NameInMap("ETag")
        public String ETag;

        /**
         * <p>The name of the object.</p>
         * 
         * <strong>example:</strong>
         * <p>ceshi.txt1617853706546</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The time when the object was last modified.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-04-08T03:48:47.488Z</p>
         */
        @NameInMap("LastModified")
        public String lastModified;

        /**
         * <p>The size of the object in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("Size")
        public Long size;

        public static ListObjectsResponseBodyContents build(java.util.Map<String, ?> map) throws Exception {
            ListObjectsResponseBodyContents self = new ListObjectsResponseBodyContents();
            return TeaModel.build(map, self);
        }

        public ListObjectsResponseBodyContents setETag(String ETag) {
            this.ETag = ETag;
            return this;
        }
        public String getETag() {
            return this.ETag;
        }

        public ListObjectsResponseBodyContents setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListObjectsResponseBodyContents setLastModified(String lastModified) {
            this.lastModified = lastModified;
            return this;
        }
        public String getLastModified() {
            return this.lastModified;
        }

        public ListObjectsResponseBodyContents setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

    }

}
