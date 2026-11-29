package com.faendir.awscdkkt.generated.interfaces.rds

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.rds.DBSnapshotReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildDBSnapshotReference(initializer: @AwsCdkDsl DBSnapshotReference.Builder.() -> Unit = {}): DBSnapshotReference = DBSnapshotReference.Builder().apply(initializer).build()
