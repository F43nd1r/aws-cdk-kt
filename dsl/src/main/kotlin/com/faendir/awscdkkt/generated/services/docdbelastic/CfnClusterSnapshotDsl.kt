package com.faendir.awscdkkt.generated.services.docdbelastic

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.docdbelastic.CfnClusterSnapshot
import software.amazon.awscdk.services.docdbelastic.CfnClusterSnapshotProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnClusterSnapshot(
  id: String,
  props: CfnClusterSnapshotProps,
  initializer: @AwsCdkDsl CfnClusterSnapshot.() -> Unit = {},
): CfnClusterSnapshot = CfnClusterSnapshot(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnClusterSnapshot(id: String, initializer: @AwsCdkDsl CfnClusterSnapshot.Builder.() -> Unit = {}): CfnClusterSnapshot = CfnClusterSnapshot.Builder.create(this, id).apply(initializer).build()
