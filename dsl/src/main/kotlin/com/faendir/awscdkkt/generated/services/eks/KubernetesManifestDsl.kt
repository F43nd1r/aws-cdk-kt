package com.faendir.awscdkkt.generated.services.eks

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks.KubernetesManifest
import software.amazon.awscdk.services.eks.KubernetesManifestProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.kubernetesManifest(
  id: String,
  props: KubernetesManifestProps,
  initializer: @AwsCdkDsl KubernetesManifest.() -> Unit = {},
): KubernetesManifest = KubernetesManifest(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildKubernetesManifest(id: String, initializer: @AwsCdkDsl KubernetesManifest.Builder.() -> Unit = {}): KubernetesManifest = KubernetesManifest.Builder.create(this, id).apply(initializer).build()
