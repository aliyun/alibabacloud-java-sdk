// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class Boundary extends TeaModel {
    /**
     * <p>The height in pixels (px).</p>
     * 
     * <strong>example:</strong>
     * <p>300</p>
     */
    @NameInMap("Height")
    public Long height;

    /**
     * <p>The distance of the vertex X-coordinate from the left edge, in pixels (px).</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Left")
    public Long left;

    /**
     * <p>The closed polygon area enclosed by multiple points. This is valid when the boundary describes a polygon box instead of a rectangular box. &gt;Notice: This field and the rectangular area parameters composed of Width, Height, Left, and Top are mutually exclusive. The boundary description can only be a rectangular box or a polygon box, and the specific type matches the shape of the box content.</p>
     */
    @NameInMap("Polygon")
    public java.util.List<PointInt64> polygon;

    /**
     * <p>The distance of the vertex Y-coordinate from the top edge, in pixels (px).</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("Top")
    public Long top;

    /**
     * <p>The width in pixels (px).</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Width")
    public Long width;

    public static Boundary build(java.util.Map<String, ?> map) throws Exception {
        Boundary self = new Boundary();
        return TeaModel.build(map, self);
    }

    public Boundary setHeight(Long height) {
        this.height = height;
        return this;
    }
    public Long getHeight() {
        return this.height;
    }

    public Boundary setLeft(Long left) {
        this.left = left;
        return this;
    }
    public Long getLeft() {
        return this.left;
    }

    public Boundary setPolygon(java.util.List<PointInt64> polygon) {
        this.polygon = polygon;
        return this;
    }
    public java.util.List<PointInt64> getPolygon() {
        return this.polygon;
    }

    public Boundary setTop(Long top) {
        this.top = top;
        return this;
    }
    public Long getTop() {
        return this.top;
    }

    public Boundary setWidth(Long width) {
        this.width = width;
        return this;
    }
    public Long getWidth() {
        return this.width;
    }

}
