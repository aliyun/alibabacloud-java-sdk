// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class OctreeOption extends TeaModel {
    /**
     * <p>Specifies whether to downsample the point cloud file. Valid values:</p>
     * <ul>
     * <li>true: Downsamples the point cloud file. The coordinates of the center point of a voxel replace the coordinates of all points within the voxel, and the color is represented by the average color of all points within the voxel. In this case, PointResolution does not take effect.</li>
     * <li>false: Performs detail encoding to encode the specific coordinates and colors within a voxel. This is implemented by calculating the offset of each point in the voxel from the lower-left corner of the voxel and using integer division by PointResolution to obtain integer coordinates. For colors, the color residual of each point relative to the average color within the voxel is encoded.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DoVoxelGridDownDownSampling")
    public Boolean doVoxelGridDownDownSampling;

    /**
     * <p>Currently, the octree only supports pcl. Default value: pcl.</p>
     * 
     * <strong>example:</strong>
     * <p>pcl</p>
     */
    @NameInMap("LibraryName")
    public String libraryName;

    /**
     * <p>The minimum block size for octree partitioning, which is the edge length of a voxel. Default value: 0.01.</p>
     * 
     * <strong>example:</strong>
     * <p>0.01</p>
     */
    @NameInMap("OctreeResolution")
    public Double octreeResolution;

    /**
     * <p>The point cloud resolution. This variable determines the precision of point coordinates during encoding. Default value: 0.01.</p>
     * 
     * <strong>example:</strong>
     * <p>0.01</p>
     */
    @NameInMap("PointResolution")
    public Double pointResolution;

    public static OctreeOption build(java.util.Map<String, ?> map) throws Exception {
        OctreeOption self = new OctreeOption();
        return TeaModel.build(map, self);
    }

    public OctreeOption setDoVoxelGridDownDownSampling(Boolean doVoxelGridDownDownSampling) {
        this.doVoxelGridDownDownSampling = doVoxelGridDownDownSampling;
        return this;
    }
    public Boolean getDoVoxelGridDownDownSampling() {
        return this.doVoxelGridDownDownSampling;
    }

    public OctreeOption setLibraryName(String libraryName) {
        this.libraryName = libraryName;
        return this;
    }
    public String getLibraryName() {
        return this.libraryName;
    }

    public OctreeOption setOctreeResolution(Double octreeResolution) {
        this.octreeResolution = octreeResolution;
        return this;
    }
    public Double getOctreeResolution() {
        return this.octreeResolution;
    }

    public OctreeOption setPointResolution(Double pointResolution) {
        this.pointResolution = pointResolution;
        return this;
    }
    public Double getPointResolution() {
        return this.pointResolution;
    }

}
