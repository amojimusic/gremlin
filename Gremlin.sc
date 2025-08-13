Gremlin {

	*new{
		arg make_buses = true, on_top = true;
		mainWindow(this, make_buses, on_top);
	}

	*mainWindow {
		arg make_buses = true, on_top = true;
		var mixerButton, lfoButton, reverbButton, reverb2Button, delayButton, filterButton, distortionButton;
		if(make_buses == true){
			this.makeBuses();
		};
		~gremMainWindow = Window.new("Gremlin", Rect(600, 400, 590, 115)).front.alwaysOnTop_(on_top).background_(Color(0.62, 0, 0));
		mixerButton = Button(~gremMainWindow, Rect(20, 30, 70, 70));
		mixerButton.states_([["", Color.black, Color(0.15, 0.15, 0.15)]]);
		mixerButton.action_({
			mixerWindow(this, on_top);
		});
		TextField(~gremMainWindow, Rect(20, 5, 70, 20)).string_("Mixer").background_(Color(0.325, 0.4, 0.5));
		lfoButton = Button(~gremMainWindow, Rect(100, 30, 70, 70));
		lfoButton.states = [["", Color.black, Color(0.15, 0.15, 0.15)]];
		lfoButton.action_({
			lfoWindow(this, on_top);
		});
		TextField(~gremMainWindow, Rect(100, 5, 70, 20)).string_("LFO").background_(Color(0.325, 0.4, 0.5));
		reverbButton = Button(~gremMainWindow, Rect(180, 30, 70, 70));
		reverbButton.states_([["", Color.black, Color(0.15, 0.15, 0.15)]]);
		TextField(~gremMainWindow, Rect(180, 5, 70, 20)).string_("Reverb 1").background_(Color(0.325, 0.4, 0.5));
		reverb2Button = Button(~gremMainWindow, Rect(260, 30, 70, 70));
		reverb2Button.states = [["", Color.black, Color(0.15, 0.15, 0.15)]];
		TextField(~gremMainWindow, Rect(260, 5, 70, 20)).string_("Reverb 2").background_(Color(0.325, 0.4, 0.5));
		delayButton = Button(~gremMainWindow, Rect(340, 30, 70, 70));
		delayButton.states = [["", Color.black, Color(0.15, 0.15, 0.15)]];
		TextField(~gremMainWindow, Rect(340, 5, 70, 20)).string_("Delay").background_(Color(0.325, 0.4, 0.5));
		filterButton = Button(~gremMainWindow, Rect(420, 30, 70, 70));
		filterButton.states = [["", Color.black, Color(0.15, 0.15, 0.15)]];
		TextField(~gremMainWindow, Rect(420, 5, 70, 20)).string_("Filter").background_(Color(0.325, 0.4, 0.5));
		distortionButton = Button(~gremMainWindow, Rect(500, 30, 70, 70));
		distortionButton.states = [["", Color.black, Color(0.15, 0.15, 0.15)]];
		TextField(~gremMainWindow, Rect(500, 5, 70, 20)).string_("Distortion").background_(Color(0.325, 0.4, 0.5));
	}

	*makeBuses {
		if(~gremMainBus.notNil){
			"buses already made".postln;
		};
		if(~gremMainBus.isNil){
			~gremMainBus = Bus.audio(Server.local, 2);
			~gremDrumBus = Bus.audio(Server.local, 2);
			~gremSynthBus = Bus.audio(Server.local, 2);
			~gremAltBus1 = Bus.audio(Server.local, 2);
			~gremAltBus2 = Bus.audio(Server.local, 2);
			~gremAltBus3 = Bus.audio(Server.local, 2);
			~gremLfo1Bus = Bus.control(Server.local, 1);
			~gremLfo2Bus = Bus.control(Server.local, 1);
			~gremLfo3Bus = Bus.control(Server.local, 1);
			~gremLfo4Bus = Bus.control(Server.local, 1);
			~gremLfo5Bus = Bus.control(Server.local, 1);
			~gremLfo6Bus = Bus.control(Server.local, 1);
			~gremLfo7Bus = Bus.control(Server.local, 1);
			~gremLfo8Bus = Bus.control(Server.local, 1);
			~gremLfo9Bus = Bus.control(Server.local, 1);
			~gremLfo10Bus = Bus.control(Server.local, 1);
			~gremReverbBus = Bus.audio(Server.local, 2);
			~gremReverb2Bus = Bus.audio(Server.local, 2);
			~gremDelayBus = Bus.audio(Server.local, 2);
			~gremFilterBus = Bus.audio(Server.local, 2);
			~gremDistortionBus = Bus.audio(Server.local, 2);
			~gremFmBus = Bus.audio(Server.local, 2);
			~gremModBus = Bus.audio(Server.local, 2);
			"buses made".postln;
		};




	}

	*mixerWindow {
		arg on_top = true;
		var volSpec, clipSpec, mainSlider, drumSlider, synthSlider, alt1Slider, alt2Slider, alt3Slider, clipperSlider, playButton;
		~gremMixerWindow = Window("Gremlin Mixer", Rect(50, 400, 270, 300)).front
		.alwaysOnTop_(on_top).
		background_(Color(0.62, 0, 0));
		volSpec = ControlSpec(0, 2);
		clipSpec = ControlSpec(1, 0.01);
		mainSlider = Slider(~gremMixerWindow, Rect(20, 30, 20, 260)).valueAction_(0.5);
		drumSlider = Slider(~gremMixerWindow, Rect(50, 30, 20, 260)).valueAction_(0.5);
		synthSlider = Slider(~gremMixerWindow, Rect(80, 30, 20, 260)).valueAction_(0.5);
		alt1Slider = Slider(~gremMixerWindow, Rect(110, 30, 20, 260)).valueAction_(0.5);
		alt2Slider = Slider(~gremMixerWindow, Rect(140, 30, 20, 260)).valueAction_(0.5);
		alt3Slider = Slider(~gremMixerWindow, Rect(170, 30, 20, 260)).valueAction_(0.5);
		clipperSlider = Slider(~gremMixerWindow, Rect(200, 30, 20, 260)).valueAction_(0);
		playButton = Button(~gremMixerWindow, Rect(230, 30, 30, 30)).states_([["", Color.white, Color(0.15, 0.15, 0.15)]]);
		mainSlider.background_(Color(0.325, 0.4, 0.5));
		drumSlider.background_(Color(0.325, 0.4, 0.5));
		synthSlider.background_(Color(0.325, 0.4, 0.5));
		alt1Slider.background_(Color(0.325, 0.4, 0.5));
		alt2Slider.background_(Color(0.325, 0.4, 0.5));
		alt3Slider.background_(Color(0.325, 0.4, 0.5));
		clipperSlider.background_(Color(0.325, 0.4, 0.5));

		mainSlider.action_({ |v|
			Ndef(\gremMain).set(\mainMul, volSpec.map(v.value));
		});
		drumSlider.action_({ |v|
			Ndef(\gremDrums).set(\drumsMul, volSpec.map(v.value));
		});
		synthSlider.action_({ |v|
			Ndef(\gremSynths).set(\synthsMul, volSpec.map(v.value));
		});
		alt1Slider.action_({ |v|
			Ndef(\gremAlt1).set(\alt1Mul, volSpec.map(v.value));
		});
		alt2Slider.action_({ |v|
			Ndef(\gremAlt2).set(\alt2Mul, volSpec.map(v.value));
		});
		alt3Slider.action_({ |v|
			Ndef(\gremAlt3).set(\alt3Mul, volSpec.map(v.value));
		});
		clipperSlider.action_({ |v|
			Ndef(\gremMain).set(\clip, clipSpec.map(v.value));
		});
		playButton.action_({
			if(~playSwitch.notNil){
				~playSwitch = ~playSwitch + 1;
				if(~playSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playMixNodes;
				};
				if(~playSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremMain).free;
					Ndef(\gremDrums).free;
					Ndef(\gremSynths).free;
					Ndef(\gremAlt1).free;
					Ndef(\gremAlt2).free;
					Ndef(\gremAlt3).free;
				};
			};
			if(~playSwitch.isNil){
				~playSwitch = 0;
				if(~playSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playMixNodes;
				};
				if(~playSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremMain).free;
					Ndef(\gremDrums).free;
					Ndef(\gremSynths).free;
					Ndef(\gremAlt1).free;
					Ndef(\gremAlt2).free;
					Ndef(\gremAlt3).free;
				};
			};

		});

		CmdPeriod.add({
			playButton.states_([["", Color.white, Color(0.15, 0.15, 0.15)]]);
			~playSwitch = nil;
		});
		TextField(~gremMixerWindow, Rect(20, 5, 30, 20)).string_("Main")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(50, 5, 30, 20)).string_("Drum")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(80, 5, 30, 20)).string_("Synth")
		.stringColor_(Color.white)
		.font_(Font(size: 9.25))
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(110, 5, 30, 20)).string_("Alt 1")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(140, 5, 30, 20)).string_("Alt 2")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(170, 5, 30, 20)).string_("Alt 3")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(200, 5, 30, 20)).string_("Clip")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(230, 5, 30, 20)).string_("Play")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
	}

	*playNodes{
		this.playMixNodes();
		this.playFx();
		this.playLfos();
	}

	*playFx {
		if(~gremReverbBus.notNil){
		Ndef(\gremReverb, {
			var in;
			in = In.ar(~gremReverbBus, 2);
			in = FreeVerb.ar(in, \greverb1Mix.kr(0.5), \greverb1Room.kr(0.5), \greverb1Damp.kr(0.5));
			in = in * \greverb1Mul.kr(1);
			in = Limiter.ar(in, 0.5);
		}).play;
		};
		if(~gremReverb2Bus.notNil){
			Ndef(\gremReverb2, {
				var in;
				in = In.ar(~gremReverb2Bus, 2);
				in = FreeVerb.ar(in, \greverb2mix.kr(0.5), \greverb2Room.kr(0.5), \greverb2Damp.kr(0.5));
				in = in * \greverb2Mul.kr(1);
				in = Limiter.ar(in, 0.5);
			}).play;
		};
		if(~gremDelayBus.notNil){
			Ndef(\gremDelay, {
				var in, del;
				in = In.ar(~gremDelayBus, 2);
				del = DelayN.ar(in, \gdelayTime.kr(0.5), \gdelayTime.kr);
				in = in.blend(del, 0.75 * \gdelayMix.kr(1));
				del = DelayN.ar(in, \gdelayTime.kr(0.5), \gdelayTime.kr);
				in = in.blend(del, 0.5 * \gdelayMix.kr(1));
				del = DelayN.ar(in, \gdelayTime.kr(0.5), \gdelayTime.kr);
				in = in.blend(del, 0.35 * \gdelayMix.kr(1));
				del = DelayN.ar(in, \gdelayTime.kr(0.5), \gdelayTime.kr);
				in = in.blend(del, 0.15 * \gdelayMix.kr(1));
				in = in * \gdelayMul.kr(1);
				in = Limiter.ar(in, 0.5);
			}).play;
		};
		if(~gremFilterBus.notNil){
			Ndef(\gremFilter, {
				var in;
				in = In.ar(~gremFilterBus, 2);
				in = Select.ar(\gfilterSel.kr(0), [RLPF.ar(in, \gfilterFreq.kr(1000), \gfilterQ.kr(1)), BPF.ar(in, \gfilterFreq.kr, \gfilterQ.kr), RHPF.ar(in, \gfilterFreq.kr, \gFilterQ.kr)]);
				in = in * \gfilterMul.kr(1);
				in = Limiter.ar(in, 0.5);
			}).play;
		};
		if(~gremDistortionBus.notNil){
			Ndef(\gremDistortion, {
				var in;
				in = In.ar(~gremDistortionBus, 2);
				in = in.clip(\gdistortionDrive.kr(1));
				in = in * \gdistortionMul.kr(1);
				in = Limiter.ar(in, 0.5);
			}).play;
		};

		if(~gremReverbBus.isNil){
			"reverb 1 bus not made".postln;
		};
		if(~gremReverbBus.isNil){
			"reverb 2 bus not made".postln;
		};
		if(~gremDelayBus.isNil){
			"delay bus not made".postln;
		};
		if(~gremFilterBus.isNil){
			"filter bus not made".postln;
		};
		if(~gremDistortionBus.isNil){
			"distortion bus not made".postln;
		};
	}

	*playLfos {
		~gremLfoGroup = Group.new(Server.local, \addToHead);
		if(~gremLfo1Bus.notNil){
			Ndef(\gremLfo1, {
				var sig;
				sig = Select.ar(\sel1.kr(0), [SinOsc.ar(\freq1.kr(1), 0, \amp1.kr(1)),
					LFTri.ar(\freq1.kr, 0, \amp1.kr),
					LFSaw.ar(\freq1.kr, 0, \amp1.kr),
					LFPulse.ar(\freq1.kr, 0, 0.5, \amp1.kr) * 2 - \amp1.kr,
					LFNoise0.ar(\freq1.kr, \amp1.kr)]);
				Out.kr(~gremLfo1Bus, sig);
			});
			Ndef(\gremLfo1).play;
			Ndef(\gremLfo1).group_(~gremLfoGroup);
		};
		if(~gremLfo2Bus.notNil){
			Ndef(\gremLfo2, {
				var sig;
				sig = Select.ar(\sel2.kr(0), [SinOsc.ar(\freq2.kr(1), 0, \amp2.kr(1)),
					LFTri.ar(\freq2.kr, 0, \amp2.kr),
					LFSaw.ar(\freq2.kr, 0, \amp2.kr),
					LFPulse.ar(\freq2.kr, 0, 0.5, \amp2.kr) * 2 - \amp2.kr,
					LFNoise0.ar(\freq2.kr, \amp2.kr)]);
				Out.kr(~gremLfo2Bus, sig);
			});
			Ndef(\gremLfo2).play;
			Ndef(\gremLfo2).group_(~gremLfoGroup);
		};
		if(~gremLfo3Bus.notNil){
			Ndef(\gremLfo3, {
				var sig;
				sig = Select.ar(\sel3.kr(0), [SinOsc.ar(\freq3.kr(1), 0, \amp3.kr(1)),
					LFTri.ar(\freq3.kr, 0, \amp3.kr),
					LFSaw.ar(\freq3.kr, 0, \amp3.kr),
					LFPulse.ar(\freq3.kr, 0, 0.5, \amp3.kr) * 2 - \amp3.kr,
					LFNoise0.ar(\freq3.kr, \amp3.kr)]);
				Out.kr(~gremLfo3Bus, sig);
			});
			Ndef(\gremLfo3).play;
			Ndef(\gremLfo3).group_(~gremLfoGroup);
		};
		if(~gremLfo4Bus.notNil){
			Ndef(\gremLfo4, {
				var sig;
				sig = Select.ar(\sel4.kr(0), [SinOsc.ar(\freq4.kr(1), 0, \amp4.kr(1)),
					LFTri.ar(\freq4.kr, 0, \amp4.kr),
					LFSaw.ar(\freq4.kr, 0, \amp4.kr),
					LFPulse.ar(\freq4.kr, 0, 0.5, \amp4.kr) * 2 - \amp4.kr,
					LFNoise0.ar(\freq4.kr, \amp4.kr)]);
				Out.kr(~gremLfo4Bus, sig);
			});
			Ndef(\gremLfo4).play;
			Ndef(\gremLfo4).group_(~gremLfoGroup);
		};
		if(~gremLfo5Bus.notNil){
			Ndef(\gremLfo5, {
				var sig;
				sig = Select.ar(\sel5.kr(0), [SinOsc.ar(\freq5.kr(1), 0, \amp5.kr(1)),
					LFTri.ar(\freq5.kr, 0, \amp5.kr),
					LFSaw.ar(\freq5.kr, 0, \amp5.kr),
					LFPulse.ar(\freq5.kr, 0, 0.5, \amp5.kr) * 2 - \amp5.kr,
					LFNoise0.ar(\freq5.kr, \amp5.kr)]);
				Out.kr(~gremLfo5Bus, sig);
			});
			Ndef(\gremLfo5).play;
			Ndef(\gremLfo5).group_(~gremLfoGroup);
		};
		if(~gremLfo6Bus.notNil){
			Ndef(\gremLfo6, {
				var sig;
				sig = Select.ar(\sel6.kr(0), [SinOsc.ar(\freq6.kr(1), 0, \amp6.kr(1)),
					LFTri.ar(\freq6.kr, 0, \amp6.kr),
					LFSaw.ar(\freq6.kr, 0, \amp6.kr),
					LFPulse.ar(\freq6.kr, 0, 0.5, \amp6.kr) * 2 - \amp6.kr,
					LFNoise0.ar(\freq6.kr, \amp6.kr)]);
				Out.kr(~gremLfo6Bus, sig);
			});
			Ndef(\gremLfo6).play;
			Ndef(\gremLfo6).group_(~gremLfoGroup);
		};
		if(~gremLfo7Bus.notNil){
			Ndef(\gremLfo7, {
				var sig;
				sig = Select.ar(\sel7.kr(0), [SinOsc.ar(\freq7.kr(1), 0, \amp7.kr(1)),
					LFTri.ar(\freq7.kr, 0, \amp7.kr),
					LFSaw.ar(\freq7.kr, 0, \amp7.kr),
					LFPulse.ar(\freq7.kr, 0, 0.5, \amp7.kr) * 2 - \amp7.kr,
					LFNoise0.ar(\freq7.kr, \amp7.kr)]);
				Out.kr(~gremLfo7Bus, sig);
			});
			Ndef(\gremLfo7).play;
			Ndef(\gremLfo7).group_(~gremLfoGroup);
		};
		if(~gremLfo8Bus.notNil){
			Ndef(\gremLfo8, {
				var sig;
				sig = Select.ar(\sel8.kr(0), [SinOsc.ar(\freq8.kr(1), 0, \amp8.kr(1)),
					LFTri.ar(\freq8.kr, 0, \amp8.kr),
					LFSaw.ar(\freq8.kr, 0, \amp8.kr),
					LFPulse.ar(\freq8.kr, 0, 0.5, \amp8.kr) * 2 - \amp8.kr,
					LFNoise0.ar(\freq8.kr, \amp8.kr)]);
				Out.kr(~gremLfo8Bus, sig);
			});
			Ndef(\gremLfo8).play;
			Ndef(\gremLfo8).group_(~gremLfoGroup);
		};
		if(~gremLfo9Bus.notNil){
			Ndef(\gremLfo9, {
				var sig;
				sig = Select.ar(\sel9.kr(0), [SinOsc.ar(\freq9.kr(1), 0, \amp9.kr(1)),
					LFTri.ar(\fre9.kr, 0, \amp9.kr),
					LFSaw.ar(\freq9.kr, 0, \amp9.kr),
					LFPulse.ar(\freq9.kr, 0, 0.5, \amp9.kr) * 2 - \amp9.kr,
					LFNoise0.ar(\freq9.kr, \amp9.kr)]);
				Out.kr(~gremLfo9Bus, sig);
			});
			Ndef(\gremLfo9).play;
			Ndef(\gremLfo9).group_(~gremLfoGroup);
		};
		if(~gremLfo10Bus.notNil){
			Ndef(\gremLfo10, {
				var sig;
				sig = Select.ar(\sel10.kr(0), [SinOsc.ar(\freq10.kr(1), 0, \amp10.kr(1)),
					LFTri.ar(\freq10.kr, 0, \amp10.kr),
					LFSaw.ar(\freq10.kr, 0, \amp10.kr),
					LFPulse.ar(\freq10.kr, 0, 0.5, \amp10.kr)  * 2 - \amp10.kr,
					LFNoise0.ar(\freq10.kr, \amp10.kr)]);
				Out.kr(~gremLfo10Bus, sig);
			});
			Ndef(\gremLfo10).play;
			Ndef(\gremLfo10).group_(~gremLfoGroup);
		};
			if(~gremLfo1Bus.isNil){
			"lfo 1 bus not made".postln;
		};
		if(~gremLfo2Bus.isNil){
			"lfo 2 bus not made".postln;
		};
		if(~gremLfo3Bus.isNil){
			"lfo 3 bus not made".postln;
		};
		if(~gremLfo4Bus.isNil){
			"lfo 4 bus not made".postln;
		};
		if(~gremLfo5Bus.isNil){
			"lfo 5 bus not made".postln;
		};
		if(~gremLfo6Bus.isNil){
			"lfo 6 bus not made".postln;
		};
		if(~gremLfo7Bus.isNil){
			"lfo 7 bus not made".postln;
		};
		if(~gremLfo8Bus.isNil){
			"lfo 8 bus not made".postln;
		};
		if(~gremLfo9Bus.isNil){
			"lfo 9 bus not made".postln;
		};
		if(~gremLfo10Bus.isNil){
			"lfo 10 bus not made".postln;
		};
	}

	*playMixNodes{
		~gremMixGroup = Group(Server.local, \addToTail);
		if(~gremMainBus.notNil){
			Ndef(\gremMain, {
				var in;
				in = In.ar(~gremMainBus, 2);
				in = in * \mainMul.kr(1);
				in = Clip.ar(in, \clip.kr(1).neg, \clip.kr);
				in = Clip.ar(in, -0.7, 0.7);
				Out.ar(0, in);
			});
			Ndef(\gremMain).group_(~gremMixGroup);
			Ndef(\gremMain).play;
		};
		if(~gremDrumBus.notNil){
			Ndef(\gremDrums, {
				var in;
				~gDrumOut = ~gremMainBus;
				in = In.ar(~gremDrumBus, 2);
				in = in * \drumsMul.kr(1);
				in = Limiter.ar(in, 0.5);
				Out.ar(~gDrumOut, in);
			});
			Ndef(\gremDrums).group_(~gremMixGroup);
			Ndef(\gremDrums).play;
		};
		if(~gremSynthBus.notNil){
			Ndef(\gremSynths, {
				var in;
				~gSynthOut = ~gremMainBus;
				in = In.ar(~gremSynthBus, 2);
				in = in * \synthsMul.kr(1);
				in = Clip.ar(in, -0.5, 0.5);
				Out.ar(~gSynthOut, in);
			});
			Ndef(\gremSynths).group_(~gremMixGroup);
			Ndef(\gremSynths).play;
		};
		if(~gremAltBus1.notNil){
			Ndef(\gremAlt1, {
				var in;
				~gAlt1Out = ~gremMainBus;
				in = In.ar(~gremAltBus1, 2);
				in = in * \alt1Mul.kr(1);
				in = Limiter.ar(in, 0.5);
				Out.ar(~gAlt1Out, in);
			});
			Ndef(\gremAlt1).group_(~gremMixGroup);
			Ndef(\gremAlt1).play;
		};
		if(~gremAltBus2.notNil){
			Ndef(\gremAlt2, {
				var in;
				~gAlt2Out = ~gremMainBus;
				in = In.ar(~gremAltBus2, 2);
				in = in * \alt2Mul.kr(1);
				in = Limiter.ar(in, 0.5);
				Out.ar(~gAlt2Out, in);
			});
			Ndef(\gremAlt2).group_(~gremMixGroup);
			Ndef(\gremAlt2).play;
		};
		if(~gremAltBus3.notNil){
			Ndef(\gremAlt3, {
				var in;
				~gAlt3Out = ~gremMainBus;
				in = In.ar(~gremAltBus3, 2);
				in = in * \alt3Mul.kr(1);
				in = Limiter.ar(in, 0.5);
				Out.ar(~gAlt3Out, in);
			});
			Ndef(\gremAlt3).group_(~gremMixGroup);
			Ndef(\gremAlt3).play;
		};
		if(~gremMainBus.isNil){
			"main bus not made".postln;
		};
		if(~gremDrumBus.isNil){
			"drum bus not made".postln;
		};
		if(~gremSynthBus.isNil){
			"synth bus not made".postln;
		};
		if(~gremAltBus1.isNil){
			"alt 1 bus not made".postln;
		};
		if(~gremAltBus2.isNil){
			"alt 2 bus not made".postln;
		};
		if(~gremAltBus3.isNil){
			"alt 3 bus not made".postln;
		};
	}

	*lfoWindow{
		arg on_top = true;
		var freqSpec, ampSpec, lfo1Slider, lfo2Slider, lfo3Slider, lfo4Slider, lfo5Slider, lfo6Slider, lfo7Slider,
		lfo8Slider, lfo9Slider, lfo10Slider, lfo1Knob, lfo2Knob, lfo3Knob, lfo4Knob, lfo5Knob, lfo6Knob, lfo7Knob,
		lfo8Knob, lfo9Knob, lfo10Knob, dropDown1, dropDown2, dropDown3, dropDown4, dropDown5,
		dropDown6, dropDown7, dropDown8, dropDown9, dropDown10, playButton;
		~gremLfoWindow = Window("Gremlin LFO's", Rect(0, 70, 480, 300)).background_(Color(0.62, 0, 0))
		.front
		.alwaysOnTop_(on_top);
		ampSpec = ControlSpec(0.01, 3.0, \exponential);
		freqSpec = ControlSpec(0.01, 50.0, \exponential);
		lfo1Slider = Slider(~gremLfoWindow, Rect(10, 20, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo1Knob = Knob(~gremLfoWindow, Rect(30, 55, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo2Slider = Slider(~gremLfoWindow, Rect(90, 20, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo2Knob = Knob(~gremLfoWindow, Rect(110, 55, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo3Slider = Slider(~gremLfoWindow, Rect(170, 20, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo3Knob = Knob(~gremLfoWindow, Rect(190, 55, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo4Slider = Slider(~gremLfoWindow, Rect(250, 20, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo4Knob = Knob(~gremLfoWindow, Rect(270, 55, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo5Slider = Slider(~gremLfoWindow, Rect(330, 20, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo5Knob = Knob(~gremLfoWindow, Rect(350, 55, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo6Slider = Slider(~gremLfoWindow, Rect(10, 160, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo6Knob = Knob(~gremLfoWindow, Rect(30, 195, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo7Slider = Slider(~gremLfoWindow, Rect(90, 160, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo7Knob = Knob(~gremLfoWindow, Rect(110, 195, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo8Slider = Slider(~gremLfoWindow, Rect(170, 160, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo8Knob = Knob(~gremLfoWindow, Rect(190, 195, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo9Slider = Slider(~gremLfoWindow, Rect(250, 160, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo9Knob = Knob(~gremLfoWindow, Rect(270, 195, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo10Slider = Slider(~gremLfoWindow, Rect(330, 160, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo10Knob = Knob(~gremLfoWindow, Rect(350, 195, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		dropDown1 = PopUpMenu(~gremLfoWindow, Rect(30, 110, 50, 20));
		dropDown2 = PopUpMenu(~gremLfoWindow, Rect(110, 110, 50, 20));
		dropDown3 = PopUpMenu(~gremLfoWindow, Rect(190, 110, 50, 20));
		dropDown4 = PopUpMenu(~gremLfoWindow, Rect(270, 110, 50, 20));
		dropDown5 = PopUpMenu(~gremLfoWindow, Rect(350, 110, 50, 20));
		dropDown6 = PopUpMenu(~gremLfoWindow, Rect(30, 250, 50, 20));
		dropDown7 = PopUpMenu(~gremLfoWindow, Rect(110, 250, 50, 20));
		dropDown8 = PopUpMenu(~gremLfoWindow, Rect(190, 250, 50, 20));
		dropDown9 = PopUpMenu(~gremLfoWindow, Rect(270, 250, 50, 20));
		dropDown10 = PopUpMenu(~gremLfoWindow, Rect(350, 250, 50, 20));
		playButton = Button(~gremLfoWindow,Rect(420, 50, 50, 50)).states_([["", Color.black, Color(0.15, 0.15, 0.15)]]);
		dropDown1.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown2.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown3.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown4.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown5.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown6.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown7.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown8.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown9.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown10.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		TextField(~gremLfoWindow, Rect(30, 25, 50, 20)).string_("LFO 1");
		TextField(~gremLfoWindow, Rect(110, 25, 50, 20)).string_("LFO 2");
		TextField(~gremLfoWindow, Rect(190, 25, 50, 20)).string_("LFO 3");
		TextField(~gremLfoWindow, Rect(270, 25, 50, 20)).string_("LFO 4");
		TextField(~gremLfoWindow, Rect(350, 25, 50, 20)).string_("LFO 5");
		TextField(~gremLfoWindow, Rect(420, 25, 50, 20)).string_("Play");
		TextField(~gremLfoWindow, Rect(30, 165, 50, 20)).string_("LFO 6");
		TextField(~gremLfoWindow, Rect(110, 165, 50, 20)).string_("LFO 7");
		TextField(~gremLfoWindow, Rect(190, 165, 50, 20)).string_("LFO 8");
		TextField(~gremLfoWindow, Rect(270, 165, 50, 20)).string_("LFO 9");
		TextField(~gremLfoWindow, Rect(350, 165, 50, 20)).string_("LFO 10");

		lfo1Slider.action_({ |v|
			Ndef(\gremLfo1).set(\amp1, ampSpec.map(v.value));
		});
		lfo1Knob.action_({ |v|
			Ndef(\gremLfo1).set(\freq1, freqSpec.map(v.value));
		});
		lfo2Slider.action_({ |v|
			Ndef(\gremLfo2).set(\amp2, ampSpec.map(v.value));
		});
		lfo2Knob.action_({ |v|
			Ndef(\gremLfo2).set(\freq2, freqSpec.map(v.value));
		});
		lfo3Slider.action_({ |v|
			Ndef(\gremLfo3).set(\amp3, ampSpec.map(v.value));
		});
		lfo3Knob.action_({ |v|
			Ndef(\gremLfo3).set(\freq3, freqSpec.map(v.value));
		});
		lfo4Slider.action_({ |v|
			Ndef(\gremLfo4).set(\amp4, ampSpec.map(v.value));
		});
		lfo4Knob.action_({ |v|
			Ndef(\gremLfo4).set(\freq4, freqSpec.map(v.value));
		});
		lfo5Slider.action_({ |v|
			Ndef(\gremLfo5).set(\amp5, ampSpec.map(v.value));
		});
		lfo5Knob.action_({ |v|
			Ndef(\gremLfo5).set(\freq5, freqSpec.map(v.value));
		});
		lfo6Slider.action_({ |v|
			Ndef(\gremLfo6).set(\amp6, ampSpec.map(v.value));
		});
		lfo6Knob.action_({ |v|
			Ndef(\gremLfo6).set(\freq6, freqSpec.map(v.value));
		});
		lfo7Slider.action_({ |v|
			Ndef(\gremLfo7).set(\amp7, ampSpec.map(v.value));
		});
		lfo7Knob.action_({ |v|
			Ndef(\gremLfo7).set(\freq7, freqSpec.map(v.value));
		});
		lfo8Slider.action_({ |v|
			Ndef(\gremLfo8).set(\amp8, ampSpec.map(v.value));
		});
		lfo8Knob.action_({ |v|
			Ndef(\gremLfo8).set(\freq8, freqSpec.map(v.value));
		});
		lfo9Slider.action_({ |v|
			Ndef(\gremLfo9).set(\amp9, ampSpec.map(v.value));
		});
		lfo9Knob.action_({ |v|
			Ndef(\gremLfo9).set(\freq9, freqSpec.map(v.value));
		});
		lfo10Slider.action_({ |v|
			Ndef(\gremLfo10).set(\amp10, ampSpec.map(v.value));
		});
		lfo10Knob.action_({ |v|
			Ndef(\gremLfo10).set(\freq10, freqSpec.map(v.value));
		});

			playButton.action_({
			if(~playLSwitch.notNil){
				~playLSwitch = ~playLSwitch + 1;
				if(~playLSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playLfos;
				};
				if(~playLSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
						Ndef(\gremLfo1).free;
						Ndef(\gremLfo2).free;
						Ndef(\gremLfo3).free;
						Ndef(\gremLfo4).free;
						Ndef(\gremLfo5).free;
						Ndef(\gremLfo6).free;
						Ndef(\gremLfo7).free;
						Ndef(\gremLfo8).free;
						Ndef(\gremLfo9).free;
						Ndef(\gremLfo10).free;
				};
				};
			if(~playLSwitch.isNil){
				~playLSwitch = 0;
				if(~playLSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playLfos;
				};
				if(~playLSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
						Ndef(\gremLfo1).free;
						Ndef(\gremLfo2).free;
						Ndef(\gremLfo3).free;
						Ndef(\gremLfo4).free;
						Ndef(\gremLfo5).free;
						Ndef(\gremLfo6).free;
						Ndef(\gremLfo7).free;
						Ndef(\gremLfo8).free;
						Ndef(\gremLfo9).free;
						Ndef(\gremLfo10).free;
				};
			};

		});

		dropDown1.action_({|v|
			Ndef(\gremLfo1).set(\sel1, v.value);
		});
		dropDown2.action_({|v|
			Ndef(\gremLfo2).set(\sel2, v.value);
		});
		dropDown3.action_({|v|
			Ndef(\gremLfo3).set(\sel3, v.value);
		});
		dropDown4.action_({|v|
			Ndef(\gremLfo4).set(\sel4, v.value);
		});
		dropDown5.action_({|v|
			Ndef(\gremLfo5).set(\sel5, v.value);
		});
		dropDown6.action_({|v|
			Ndef(\gremLfo6).set(\sel6, v.value);
		});
		dropDown7.action_({|v|
			Ndef(\gremLfo7).set(\sel7, v.value);
		});
		dropDown8.action_({|v|
			Ndef(\gremLfo8).set(\sel8, v.value);
		});
		dropDown9.action_({|v|
			Ndef(\gremLfo9).set(\sel9, v.value);
		});
		dropDown10.action_({|v|
			Ndef(\gremLfo10).set(\sel10, v.value);
		});

		CmdPeriod.add({
			playButton.states_([["", Color.white, Color(0.15, 0.15, 0.15)]]);
			~playLSwitch = nil;
		});

	}


}

