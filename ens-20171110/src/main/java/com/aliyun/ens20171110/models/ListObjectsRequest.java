// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class ListObjectsRequest extends TeaModel {
    /**
     * <p>The name of the bucket.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("BucketName")
    public String bucketName;

    /**
     * <p>The continuation token used for listing objects. If the maximum number of objects to return is reached and the listing is not complete, the response includes NextContinuationToken as the continuation token for the next listing.</p>
     * 
     * <strong>example:</strong>
     * <p>test1.txt</p>
     */
    @NameInMap("ContinuationToken")
    public String continuationToken;

    /**
     * <p>The encoding type of object names in the response. Only URL encoding is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>url</p>
     */
    @NameInMap("EncodingType")
    public String encodingType;

    /**
     * <p>The starting point for listing objects. Objects are returned in alphabetical order starting from the marker. The marker is used to paginate results. The length of this parameter must be less than 1,024 bytes. If the marker does not exist in the list during a conditional query, the listing starts from the next object in alphabetical order after the marker.</p>
     * 
     * <strong>example:</strong>
     * <p>a</p>
     */
    @NameInMap("Marker")
    public String marker;

    /**
     * <p>The maximum number of objects to list. Valid values: 0 to 1000. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxKeys")
    public Long maxKeys;

    /**
     * <p>The prefix that returned objects must match. When you query objects by prefix, the returned object names still include the prefix. The length of this parameter must be less than 1,000 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>b</p>
     */
    @NameInMap("Prefix")
    public String prefix;

    /**
     * <p>The starting point for listing objects. Objects are returned in alphabetical order starting from the specified start-after value. The start-after value is used to paginate results. The length of this parameter must be less than 1,000 bytes. If the start-after value does not exist in the list during a conditional query, the listing starts from the next object in alphabetical order after the start-after value.</p>
     * 
     * <strong>example:</strong>
     * <p>b</p>
     */
    @NameInMap("StartAfter")
    public String startAfter;

    public static ListObjectsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListObjectsRequest self = new ListObjectsRequest();
        return TeaModel.build(map, self);
    }

    public ListObjectsRequest setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public ListObjectsRequest setContinuationToken(String continuationToken) {
        this.continuationToken = continuationToken;
        return this;
    }
    public String getContinuationToken() {
        return this.continuationToken;
    }

    public ListObjectsRequest setEncodingType(String encodingType) {
        this.encodingType = encodingType;
        return this;
    }
    public String getEncodingType() {
        return this.encodingType;
    }

    public ListObjectsRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }
    public String getMarker() {
        return this.marker;
    }

    public ListObjectsRequest setMaxKeys(Long maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }
    public Long getMaxKeys() {
        return this.maxKeys;
    }

    public ListObjectsRequest setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }
    public String getPrefix() {
        return this.prefix;
    }

    public ListObjectsRequest setStartAfter(String startAfter) {
        this.startAfter = startAfter;
        return this;
    }
    public String getStartAfter() {
        return this.startAfter;
    }

}
