package com.faendir.awscdkkt.generated.services.kinesisanalyticsv2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.kinesisanalyticsv2.CfnSnapshot
import software.amazon.awscdk.services.kinesisanalyticsv2.CfnSnapshotProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSnapshot(
  id: String,
  props: CfnSnapshotProps,
  initializer: @AwsCdkDsl CfnSnapshot.() -> Unit = {},
): CfnSnapshot = CfnSnapshot(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSnapshot(id: String, initializer: @AwsCdkDsl CfnSnapshot.Builder.() -> Unit = {}): CfnSnapshot = CfnSnapshot.Builder.create(this, id).apply(initializer).build()
