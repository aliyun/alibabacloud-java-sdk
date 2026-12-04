// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListImagesRequest extends TeaModel {
    /**
     * <p>The pagination cursor. Omit this parameter for the first query. For subsequent queries, use the marker returned from the previous page.</p>
     * 
     * <strong>example:</strong>
     * <p>example_next_marker</p>
     */
    @NameInMap("marker")
    public String marker;

    /**
     * <p>The maximum number of images to return in this query. The value must be a positive integer. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxItem")
    public Integer maxItem;

    /**
     * <p>The name prefix of the image.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("prefix")
    public String prefix;

    /**
     * <p>The image type. Valid values: custom for custom images (default) and builtin for built-in images.</p>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("type")
    public String type;

    public static ListImagesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListImagesRequest self = new ListImagesRequest();
        return TeaModel.build(map, self);
    }

    public ListImagesRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }
    public String getMarker() {
        return this.marker;
    }

    public ListImagesRequest setMaxItem(Integer maxItem) {
        this.maxItem = maxItem;
        return this;
    }
    public Integer getMaxItem() {
        return this.maxItem;
    }

    public ListImagesRequest setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }
    public String getPrefix() {
        return this.prefix;
    }

    public ListImagesRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
