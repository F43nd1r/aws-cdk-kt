@file:Suppress("DEPRECATION")

package com.faendir.awscdkkt.generated.services.kinesisanalytics

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Deprecated
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import software.amazon.awscdk.services.kinesisanalytics.CfnSnapshotV2
import software.amazon.awscdk.services.kinesisanalytics.CfnSnapshotV2Props
import software.constructs.Construct

@Deprecated(message = "software.amazon.awscdk.services.kinesisanalytics.CfnSnapshotV2 is deprecated in CDK.")
@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSnapshotV2(
  id: String,
  props: CfnSnapshotV2Props,
  initializer: @AwsCdkDsl CfnSnapshotV2.() -> Unit = {},
): CfnSnapshotV2 = CfnSnapshotV2(this, id, props).apply(initializer)

@Deprecated(message = "software.amazon.awscdk.services.kinesisanalytics.CfnSnapshotV2 is deprecated in CDK.")
@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSnapshotV2(id: String, initializer: @AwsCdkDsl CfnSnapshotV2.Builder.() -> Unit = {}): CfnSnapshotV2 = CfnSnapshotV2.Builder.create(this, id).apply(initializer).build()
